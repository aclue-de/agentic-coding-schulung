**User Story:** Die Produktsuche baut das SQL per String-Konkatenation aus dem Suchbegriff — angreifbar.

**Akzeptanzkriterien:**
- Query auf Parameter-Binding (Prepared Statement) umgestellt.
- Test mit bösartigem Suchbegriff (z. B. `'; DROP TABLE products; --`) zeigt: keine Wirkung mehr.

**Betroffen:** `backend` — `ProductSearchRepository.java`.
