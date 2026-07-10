import { Button } from '@/shared/components/Button'
import type { CartItem } from '@/shared/cart/CartContext'

interface Props {
  item: CartItem
  onQuantityChange: (quantity: number) => void
  onRemove: () => void
}

// One line in the cart: product, unit price, editable quantity, line total, remove.
export function CartLine({ item, onQuantityChange, onRemove }: Props) {
  return (
    <li className="cart-line">
      <div className="cart-line__info">
        <span className="cart-line__name">{item.name}</span>
        <span className="cart-line__unit">{(item.priceCents / 100).toFixed(2)} € / Stück</span>
      </div>
      <input
        className="cart-line__qty"
        type="number"
        min={1}
        value={item.quantity}
        onChange={(e) => onQuantityChange(Number(e.target.value))}
        aria-label={`Menge für ${item.name}`}
      />
      <span className="cart-line__total">{((item.priceCents * item.quantity) / 100).toFixed(2)} €</span>
      <Button
        className="btn cart-line__remove"
        onClick={onRemove}
        aria-label={`${item.name} aus dem Warenkorb entfernen`}
      >
        Entfernen
      </Button>
    </li>
  )
}
