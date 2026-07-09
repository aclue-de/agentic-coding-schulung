import { useQuery } from '@tanstack/react-query'
import { fetchProducts } from '../api/catalogApi'

// One query hook per data source — caching/loading/error come from TanStack Query.
export function useProducts(withOffers = false) {
  return useQuery({
    queryKey: ['products', { withOffers }],
    queryFn: () => fetchProducts(withOffers),
  })
}
