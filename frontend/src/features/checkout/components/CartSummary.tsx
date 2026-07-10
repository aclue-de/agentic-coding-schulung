import { Card } from '@/shared/components/Card'
import { Button } from '@/shared/components/Button'

interface Props {
  totalCents: number | undefined
  onClear: () => void
  onProceed: () => void
}

// Cart summary: authoritative total (from the backend quote) + actions.
export function CartSummary({ totalCents, onClear, onProceed }: Props) {
  return (
    <Card>
      <div className="cart-summary">
        <div className="cart-summary__row">
          <span>Summe (inkl. Staffelrabatte)</span>
          <strong className="cart-summary__total">
            {totalCents !== undefined ? `${(totalCents / 100).toFixed(2)} €` : '…'}
          </strong>
        </div>
        <div className="cart-summary__actions">
          <Button className="btn" onClick={onClear}>
            Warenkorb leeren
          </Button>
          <Button className="btn cart-summary__proceed" onClick={onProceed}>
            Weiter zur Abholung
          </Button>
        </div>
      </div>
    </Card>
  )
}
