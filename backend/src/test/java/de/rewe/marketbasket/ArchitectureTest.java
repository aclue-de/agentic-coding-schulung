package de.rewe.marketbasket;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.library.Architectures;

/**
 * Enforces the layered architecture from ADR-0003: api → core → data. Dependencies only point
 * downward (no cycles) and the api layer never "reaches through" to the data layer.
 */
@AnalyzeClasses(packages = "de.rewe.marketbasket", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    @ArchTest
    static final ArchRule layers_are_respected =
            Architectures.layeredArchitecture().consideringOnlyDependenciesInLayers()
                    .layer("Api").definedBy("de.rewe.marketbasket.api..")
                    .layer("Core").definedBy("de.rewe.marketbasket.core..")
                    .layer("Data").definedBy("de.rewe.marketbasket.data..")
                    .whereLayer("Api").mayNotBeAccessedByAnyLayer()
                    .whereLayer("Core").mayOnlyBeAccessedByLayers("Api")
                    .whereLayer("Data").mayOnlyBeAccessedByLayers("Core");
}
