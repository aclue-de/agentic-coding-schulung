import { useQuery } from '@tanstack/react-query'
import { fetchProducts } from '../api/catalogApi'

// Ein Query-Hook je Datenquelle — Caching/Loading/Error kommen von TanStack Query.
export function useProducts(withOffers = false) {
  return useQuery({
    queryKey: ['products', { withOffers }],
    queryFn: () => fetchProducts(withOffers),
  })
}
