import { useQuery, keepPreviousData } from '@tanstack/react-query'
import { fetchCatalog, type CatalogQuery } from '../api/catalogApi'

// Server-side catalog page for the given filter/sort/page. keepPreviousData avoids a flicker/height jump
// while the next page or filter result loads.
export function useCatalog(query: CatalogQuery) {
  return useQuery({
    queryKey: ['catalog', query],
    queryFn: () => fetchCatalog(query),
    placeholderData: keepPreviousData,
  })
}
