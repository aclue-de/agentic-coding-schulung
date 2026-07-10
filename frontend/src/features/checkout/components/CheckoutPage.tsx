import { useCart } from '@/shared/cart/CartContext'
import { useQuote } from '../hooks/useQuote'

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
      <ul className="cart-list">
        {items.map((item) => (
          <li key={item.productId} className="cart-line">
            <span className="cart-line__name">{item.name}</span>
            <input
              type="number"
              min={1}
              value={item.quantity}
              onChange={(e) => setQuantity(item.productId, Number(e.target.value))}
              aria-label={`Menge für ${item.name}`}
            />
            <span>{((item.priceCents * item.quantity) / 100).toFixed(2)} €</span>
            <button className="btn" onClick={() => removeProduct(item.productId)}>
              Entfernen
            </button>
          </li>
        ))}
      </ul>
      <p className="cart-total">
        Summe (inkl. Staffelrabatte):{' '}
        <strong>{quote.data ? `${(quote.data.totalCents / 100).toFixed(2)} €` : '…'}</strong>
      </p>
      <button className="btn" onClick={clear}>
        Warenkorb leeren
      </button>
    </main>
  )
}
