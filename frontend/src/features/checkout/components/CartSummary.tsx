import { Card } from '@/shared/components/Card'
import { Button } from '@/shared/components/Button'
import type { Quote } from '../api/checkoutApi'

interface Props {
  quote: Quote | undefined
  onClear: () => void
  onProceed: () => void
}

const euro = (cents: number) => `${(cents / 100).toFixed(2)} €`

// Cart summary: authoritative price breakdown (from the backend quote), minimum-order gate + actions.
export function CartSummary({ quote, onClear, onProceed }: Props) {
  const belowMinimum = quote !== undefined && quote.totalCents < quote.minOrderCents

  return (
    <Card>
      <div className="cart-summary">
        <div className="cart-summary__lines">
          <div className="cart-summary__row">
            <span>Zwischensumme</span>
            <span>{quote ? euro(quote.subtotalCents) : '…'}</span>
          </div>
          {quote && quote.discountCents > 0 && (
            <div className="cart-summary__row cart-summary__row--discount">
              <span>Staffelrabatt</span>
              <span>−{euro(quote.discountCents)}</span>
            </div>
          )}
          <div className="cart-summary__row cart-summary__row--total">
            <span>Summe</span>
            <strong className="cart-summary__total">{quote ? euro(quote.totalCents) : '…'}</strong>
          </div>
        </div>

        {quote && quote.vatGroups.length > 0 && (
          <div className="cart-summary__vat">
            <span className="cart-summary__vat-label">darin enthalten</span>
            {quote.vatGroups.map((group) => (
              <div key={group.ratePercent} className="cart-summary__vat-row">
                <span>{group.ratePercent} % MwSt</span>
                <span>{euro(group.vatCents)}</span>
              </div>
            ))}
          </div>
        )}

        <p className="cart-summary__hint">
          Mengenrabatt je Artikel: ab 3 Stück 5 %, ab 6 Stück 10 %, ab 12 Stück 15 %.
        </p>

        {belowMinimum && quote && (
          <p className="cart-summary__note" role="status">
            Noch {euro(quote.minOrderCents - quote.totalCents)} bis zum Mindestbestellwert von{' '}
            {euro(quote.minOrderCents)}.
          </p>
        )}

        <div className="cart-summary__actions">
          <Button className="btn" onClick={onClear}>
            Warenkorb leeren
          </Button>
          <Button className="btn cart-summary__proceed" onClick={onProceed} disabled={belowMinimum}>
            Weiter zur Abholung
          </Button>
        </div>
      </div>
    </Card>
  )
}
