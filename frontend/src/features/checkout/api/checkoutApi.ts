import { apiClient } from '@/shared/api/apiClient'

export interface QuoteItem {
  productId: number
  quantity: number
}

export interface Quote {
  subtotalCents: number
  discountCents: number
  totalCents: number
  minOrderCents: number
}

// Asks the backend for the authoritative total (incl. staggered discounts) for the given cart lines.
export function fetchQuote(items: QuoteItem[]): Promise<Quote> {
  return apiClient.post<Quote>('/checkout/quote', { items })
}
