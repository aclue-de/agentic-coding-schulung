import { useQuery, keepPreviousData } from '@tanstack/react-query'
import { fetchQuote, type QuoteItem } from '../api/checkoutApi'

// Server-priced cart total; recomputed whenever the cart lines change. keepPreviousData holds the last
// result during each refetch so the summary/lines don't collapse to "…" — which made the page height
// (and the scrollbar) jump on every quantity change.
export function useQuote(items: QuoteItem[]) {
  return useQuery({
    queryKey: ['quote', items],
    queryFn: () => fetchQuote(items),
    enabled: items.length > 0,
    placeholderData: keepPreviousData,
  })
}
