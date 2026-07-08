import { ProductCard } from './ProductCard'
import type { Product } from '../types/product'

export function ProductList({ products }: { products: Product[] }) {
  if (products.length === 0) return <p>Keine Produkte.</p>
  return (
    <div className="product-list">
      {products.map((product) => (
        <ProductCard key={product.id} product={product} />
      ))}
    </div>
  )
}
