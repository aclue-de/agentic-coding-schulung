import { Button } from '@/shared/components/Button'
import type { CartItem } from '@/shared/cart/CartContext'
import type { QuoteLine } from '../api/checkoutApi'

interface Props {
  item: CartItem
  quoteLine?: QuoteLine
  onQuantityChange: (quantity: number) => void
  onRemove: () => void
}

const euro = (cents: number) => `${(cents / 100).toFixed(2)} €`

// One line in the cart: product, unit price, editable quantity, line total (net, with discount) and remove.
export function CartLine({ item, quoteLine, onQuantityChange, onRemove }: Props) {
  // Prices come from the backend quote; before it loads, fall back to the naive gross line total.
  const grossCents = quoteLine ? quoteLine.grossCents : item.priceCents * item.quantity
  const payableCents = quoteLine ? quoteLine.payableCents : grossCents
  const discountPercent = quoteLine && quoteLine.discountCents > 0 ? quoteLine.discountPercent : 0
  const discounted = discountPercent > 0

  return (
    <li className="cart-line">
      <div className="cart-line__info">
        <span className="cart-line__name">{item.name}</span>
        <span className="cart-line__unit">
          {euro(item.priceCents)} / Stück
          {discounted && ` · −${discountPercent} % Mengenrabatt`}
        </span>
      </div>
      <input
        className="cart-line__qty"
        type="number"
        min={1}
        value={item.quantity}
        onChange={(e) => onQuantityChange(Number(e.target.value))}
        aria-label={`Menge für ${item.name}`}
      />
      <span className="cart-line__total">
        {discounted && <span className="cart-line__gross">{euro(grossCents)}</span>}
        <span>{euro(payableCents)}</span>
      </span>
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
