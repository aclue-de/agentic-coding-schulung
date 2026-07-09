import { Card } from '@/shared/components/Card'
import { OfferBadge } from './OfferBadge'
import type { Product } from '../types/product'

export function ProductCard({ product }: { product: Product }) {
  return (
    <Card>
      <h3>{product.name}</h3>
      <p>{(product.priceCents / 100).toFixed(2)} €</p>
      <div>
        {(product.offers ?? []).map((offer) => (
          <OfferBadge key={offer.id} offer={offer} />
        ))}
      </div>
    </Card>
  )
}
