import { apiClient } from '@/shared/api/apiClient'

export interface QuoteItem {
  productId: number
  quantity: number
}

export interface QuoteLine {
  productId: number
  quantity: number
  unitPriceCents: number
  grossCents: number
  discountPercent: number
  discountCents: number
  netCents: number
}

export interface Quote {
  lines: QuoteLine[]
  subtotalCents: number
  discountCents: number
  totalCents: number
  minOrderCents: number
}

// Asks the backend for the authoritative total (incl. staggered discounts) for the given cart lines.
export function fetchQuote(items: QuoteItem[]): Promise<Quote> {
  return apiClient.post<Quote>('/checkout/quote', { items })
}
