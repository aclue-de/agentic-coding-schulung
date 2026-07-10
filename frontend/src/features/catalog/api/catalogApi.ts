import { apiClient } from '@/shared/api/apiClient'
import type { Product } from '../types/product'

export interface ProductPage {
  content: Product[]
  page: number
  size: number
  totalElements: number
  totalPages: number
}

/** The catalog view state — mirrored 1:1 into the URL query so it is shareable/bookmarkable (ADR-0005). */
export interface CatalogQuery {
  tags: string[]
  q: string
  sort: string // "<field>,<dir>" — field ∈ {name, price}
  page: number
  size: number
}

export function fetchCatalog(query: CatalogQuery): Promise<ProductPage> {
  const params = new URLSearchParams()
  query.tags.forEach((tag) => params.append('tags', tag))
  if (query.q) params.set('q', query.q)
  params.set('sort', query.sort)
  params.set('page', String(query.page))
  params.set('size', String(query.size))
  return apiClient.get<ProductPage>(`/products?${params.toString()}`)
}
