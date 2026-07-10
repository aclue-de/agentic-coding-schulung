import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { Card } from '@/shared/components/Card'
import { Button } from '@/shared/components/Button'
import { useCart } from '@/shared/cart/CartContext'
import { useQuote } from '../hooks/useQuote'
import { useReserve } from '../hooks/useReserve'
import { CartLine } from './CartLine'
import { CartSummary } from './CartSummary'
import { SlotPicker } from './SlotPicker'
import { ReservationConfirmation } from './ReservationConfirmation'
import type { Reservation } from '../api/slotsApi'

type Step = 'cart' | 'slot'

export function CheckoutPage() {
  const navigate = useNavigate()
  const { items, setQuantity, removeProduct, clear } = useCart()
  const quote = useQuote(items.map((i) => ({ productId: i.productId, quantity: i.quantity })))

  const [step, setStep] = useState<Step>('cart')
  const [reservation, setReservation] = useState<Reservation | null>(null)

  const reserve = useReserve((created) => {
    setReservation(created)
    clear()
  })

  // 1) Success — a slot has been reserved (cart already cleared).
  if (reservation) {
    return (
      <main>
        <h1>Abholung</h1>
        <ReservationConfirmation reservation={reservation} onDone={() => navigate('/catalog')} />
      </main>
    )
  }

  // 2) Empty cart.
  if (items.length === 0) {
    return (
      <main>
        <h1>Warenkorb</h1>
        <p>Dein Warenkorb ist leer.</p>
      </main>
    )
  }

  // 3) Slot selection.
  if (step === 'slot') {
    const reserveError = reserve.isError
      ? 'Reservierung fehlgeschlagen — bitte ein anderes Fenster wählen.'
      : undefined
    return (
      <main>
        <h1>Abholung</h1>
        <Button className="btn checkout__back" onClick={() => setStep('cart')}>
          ← Zurück zum Warenkorb
        </Button>
        <SlotPicker
          onReserve={(slotId) =>
            reserve.mutate({
              slotId,
              items: items.map((i) => ({ productId: i.productId, quantity: i.quantity })),
            })
          }
          reserving={reserve.isPending}
          error={reserveError}
        />
      </main>
    )
  }

  // 4) Cart review — per-line prices come from the quote.
  const lineByProduct = new Map((quote.data?.lines ?? []).map((line) => [line.productId, line] as const))
  return (
    <main>
      <h1>Warenkorb</h1>
      <Card>
        <ul className="cart-list">
          {items.map((item) => (
            <CartLine
              key={item.productId}
              item={item}
              quoteLine={lineByProduct.get(item.productId)}
              onQuantityChange={(quantity) => setQuantity(item.productId, quantity)}
              onRemove={() => removeProduct(item.productId)}
            />
          ))}
        </ul>
      </Card>
      <div className="checkout__summary">
        <CartSummary quote={quote.data} onClear={clear} onProceed={() => setStep('slot')} />
      </div>
    </main>
  )
}
