**User Story:** Als Kunde möchte ich den Katalog nach Kategorie, Tags, Preis und Namen **filtern**,
**sortieren** und seitenweise **durchblättern** — und meine Auswahl als **Link teilen** können, damit ich
schnell finde und eine Auswahl mit anderen teilen kann.

**Akzeptanzkriterien:**
- Der Katalog lässt sich nach Kategorie, Tags (bio/vegan), Preis und Name filtern.
- Er ist nach Name oder Preis (auf-/absteigend) sortierbar.
- Der Katalog wird **seitenweise** geladen (nicht alles auf einmal); man kann blättern.
- Filter, Sortierung und Seite lassen sich **per Link teilen** — ein aufgerufener Link zeigt denselben Katalog.
- Auch bei größerem Katalog bleibt die Ansicht schnell.

**Betroffen:** Backend-Katalog (`api`/`core`/`data`), `CatalogPage.tsx` + Filter/Pager, `api/openapi.yaml`.
