import type { Offer } from '../types/product'

// Discount badge — accessible: solid brand red on white (good contrast), readable size, descriptive label.
export function OfferBadge({ offer }: { offer: Offer }) {
  return (
    <span
      className="offer-badge"
      aria-label={`${offer.discountPercent} Prozent Rabatt: ${offer.description}`}
    >
      -{offer.discountPercent}%
    </span>
  )
}
