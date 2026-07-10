import { Card } from '@/shared/components/Card'
import { Badge } from '@/shared/components/Badge'
import { OfferBadge } from './OfferBadge'
import type { Product } from '../types/product'

export function ProductCard({ product }: { product: Product }) {
  return (
    <Card>
      <div className="product-card__category">{product.category}</div>
      <h3 className="product-card__name">{product.name}</h3>
      <p className="product-card__price">{(product.priceCents / 100).toFixed(2)} €</p>
      <div className="product-card__tags">
        {product.tags.map((tag) => (
          <Badge key={tag}>{tag}</Badge>
        ))}
      </div>
      <div>
        {(product.offers ?? []).map((offer) => (
          <OfferBadge key={offer.id} offer={offer} />
        ))}
      </div>
    </Card>
  )
}
