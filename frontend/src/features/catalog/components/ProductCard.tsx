import { Card } from '@/shared/components/Card'
import { Badge } from '@/shared/components/Badge'
import { Button } from '@/shared/components/Button'
import { useCart } from '@/shared/cart/CartContext'
import { OfferBadge } from './OfferBadge'
import type { Product } from '../types/product'

export function ProductCard({ product }: { product: Product }) {
  const { addProduct } = useCart()
  return (
    <Card>
      <div className="product-card__body">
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
      </div>
      <Button className="btn product-card__add" onClick={() => addProduct(product)}>
        In den Warenkorb
      </Button>
    </Card>
  )
}
