package de.rewe.marketbasket.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.yaml.snakeyaml.Yaml;

/**
 * Contract test for issue #9 (OpenAPI drift): the response schemas documented in api/openapi.yaml must match
 * what the controllers actually return — same field names, no more, no less. Renaming, adding or dropping a
 * response field without updating the spec (or vice versa) turns this test red. Green on solution because the
 * contract is in sync; it is the CI job that would fail on a branch where the API drifted from the spec.
 * (Uses snakeyaml, already on the classpath via Spring Boot — no extra dependency.)
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class OpenApiContractTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper json = new ObjectMapper();

    private static Map<String, Object> openapi;

    @BeforeAll
    static void loadOpenApiSpec() throws Exception {
        // Resolve independent of the working directory: Gradle runs from backend/, an IDE may run from the repo root.
        Path spec = firstExisting(Path.of("api/openapi.yaml"), Path.of("backend/api/openapi.yaml"));
        assertThat(spec).as("api/openapi.yaml must be resolvable (run from backend/ or the repo root)").isNotNull();
        openapi = new Yaml().load(Files.readString(spec));
    }

    private static Path firstExisting(Path... candidates) {
        for (Path candidate : candidates) {
            if (Files.exists(candidate)) {
                return candidate;
            }
        }
        return null;
    }

    @Test
    void slots_response_matches_documented_SlotReply() throws Exception {
        JsonNode body = getJson("/slots");
        assertThat(body.isArray()).isTrue();
        assertThat(body).as("pickup slots are seeded, so the list is not empty").isNotEmpty();
        assertThat(fieldNames(body.get(0)))
                .containsExactlyInAnyOrderElementsOf(documentedProperties("SlotReply"));
    }

    @Test
    void catalog_response_matches_documented_ProductPageReply() throws Exception {
        assertThat(fieldNames(getJson("/products")))
                .containsExactlyInAnyOrderElementsOf(documentedProperties("ProductPageReply"));
    }

    @Test
    void quote_response_matches_documented_QuoteReply_and_QuoteLine() throws Exception {
        JsonNode body = postJson("/checkout/quote", "{\"items\":[{\"productId\":1,\"quantity\":3}]}");
        assertThat(fieldNames(body))
                .containsExactlyInAnyOrderElementsOf(documentedProperties("QuoteReply"));
        assertThat(fieldNames(body.get("lines").get(0)))
                .containsExactlyInAnyOrderElementsOf(documentedProperties("QuoteLine"));
    }

    private JsonNode getJson(String path) throws Exception {
        return json.readTree(mockMvc.perform(get(path)).andReturn().getResponse().getContentAsString());
    }

    private JsonNode postJson(String path, String content) throws Exception {
        return json.readTree(mockMvc.perform(post(path).contentType(MediaType.APPLICATION_JSON).content(content))
                .andReturn().getResponse().getContentAsString());
    }

    private static List<String> fieldNames(JsonNode node) {
        List<String> names = new ArrayList<>();
        node.fieldNames().forEachRemaining(names::add);
        return names;
    }

    @SuppressWarnings("unchecked")
    private static Set<String> documentedProperties(String schema) {
        Map<String, Object> components = (Map<String, Object>) openapi.get("components");
        Map<String, Object> schemas = (Map<String, Object>) components.get("schemas");
        Map<String, Object> definition = (Map<String, Object>) schemas.get(schema);
        Map<String, Object> properties = (Map<String, Object>) definition.get("properties");
        return properties.keySet();
    }
}
