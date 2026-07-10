import { Card } from '@/shared/components/Card'
import { useCart } from '@/shared/cart/CartContext'
import { useQuote } from '../hooks/useQuote'
import { CartLine } from './CartLine'
import { CartSummary } from './CartSummary'

export function CheckoutPage() {
  const { items, setQuantity, removeProduct, clear } = useCart()
  const quote = useQuote(items.map((i) => ({ productId: i.productId, quantity: i.quantity })))

  if (items.length === 0) {
    return (
      <main>
        <h1>Warenkorb</h1>
        <p>Dein Warenkorb ist leer.</p>
      </main>
    )
  }

  return (
    <main>
      <h1>Warenkorb</h1>
      <Card>
        <ul className="cart-list">
          {items.map((item) => (
            <CartLine
              key={item.productId}
              item={item}
              onQuantityChange={(quantity) => setQuantity(item.productId, quantity)}
              onRemove={() => removeProduct(item.productId)}
            />
          ))}
        </ul>
      </Card>
      <div className="checkout__summary">
        <CartSummary totalCents={quote.data?.totalCents} onClear={clear} />
      </div>
    </main>
  )
}
