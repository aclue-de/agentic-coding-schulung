import { useQuery } from '@tanstack/react-query'
import { fetchQuote, type QuoteItem } from '../api/checkoutApi'

// Server-priced cart total; recomputed whenever the cart lines change.
export function useQuote(items: QuoteItem[]) {
  return useQuery({
    queryKey: ['quote', items],
    queryFn: () => fetchQuote(items),
    enabled: items.length > 0,
  })
}
