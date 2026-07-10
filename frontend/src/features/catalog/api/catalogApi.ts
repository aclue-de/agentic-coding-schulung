import { apiClient } from '@/shared/api/apiClient'
import type { Product } from '../types/product'

interface ProductPage {
  content: Product[]
}

// Keep-alive: the catalog endpoint is now paged. Fetch a large first page and unwrap `content` so the
// existing catalog keeps rendering; the full filter/sort/URL query follows in Kat-3.
export function fetchProducts(): Promise<Product[]> {
  return apiClient.get<ProductPage>('/products?size=200').then((page) => page.content)
}
