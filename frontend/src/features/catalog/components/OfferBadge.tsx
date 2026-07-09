import type { Offer } from '../types/product'

// Intentionally poorly designed (very low contrast, tiny, no aria-label) —
// the target of the web-design-guidelines audit in the training.
export function OfferBadge({ offer }: { offer: Offer }) {
  return (
    <span style={{ background: '#ffff00', color: '#fffff0', fontSize: 9, padding: 1 }}>
      -{offer.discountPercent}%
    </span>
  )
}
