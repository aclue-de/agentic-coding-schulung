import { apiClient } from '@/shared/api/apiClient'
import type { Product } from '../types/product'

export function fetchProducts(withOffers = false): Promise<Product[]> {
  return apiClient.get<Product[]>(`/products?withOffers=${withOffers}`)
}
