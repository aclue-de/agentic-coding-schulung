// Spiegeln die Reply-Contracts des catalog-service (eine Quelle der Wahrheit an der API-Grenze).
export interface Offer {
  id: number
  description: string
  discountPercent: number
}

export interface Product {
  id: number
  name: string
  priceCents: number // Geld als Minor-Units (int) — nie Float im Frontend
  category: string
  tags: string[] // z. B. 'bio', 'vegan'
  offers: Offer[]
}
