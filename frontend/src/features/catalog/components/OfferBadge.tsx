import type { Offer } from '../types/product'

// Bewusst schlecht gestaltet (sehr niedriger Kontrast, winzig, kein aria-Label) —
// Ziel des web-design-guidelines-Audits im Training.
export function OfferBadge({ offer }: { offer: Offer }) {
  return (
    <span style={{ background: '#ffff00', color: '#fffff0', fontSize: 9, padding: 1 }}>
      -{offer.discountPercent}%
    </span>
  )
}
