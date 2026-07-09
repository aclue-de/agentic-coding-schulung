// Mirror the backend's reply contracts (single source of truth at the API boundary).
export interface Offer {
  id: number
  description: string
  discountPercent: number
}

export interface Product {
  id: number
  name: string
  priceCents: number // money as minor units (int) — never float in the frontend
  category: string
  tags: string[] // e.g. 'bio', 'vegan'
  offers?: Offer[] // optional — the offer feature comes later (backend doesn't return it yet)
}
