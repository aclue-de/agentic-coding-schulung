import { Badge } from '@/shared/components/Badge'
import type { Slot } from '../api/slotsApi'

interface Props {
  slot: Slot
  selected: boolean
  onSelect: () => void
}

const timeFormat = new Intl.DateTimeFormat('de-DE', { hour: '2-digit', minute: '2-digit' })

// One selectable pickup window. Fully booked slots are shown but disabled.
export function SlotCard({ slot, selected, onSelect }: Props) {
  const full = slot.remainingCapacity <= 0
  const start = new Date(slot.startsAt)
  const end = new Date(slot.endsAt)

  return (
    <button
      type="button"
      className={`slot-card${selected ? ' slot-card--selected' : ''}`}
      onClick={onSelect}
      disabled={full}
      aria-pressed={selected}
    >
      <span className="slot-card__time">
        {timeFormat.format(start)}–{timeFormat.format(end)} Uhr
      </span>
      {full ? <Badge>Ausgebucht</Badge> : <span className="slot-card__free">noch {slot.remainingCapacity} frei</span>}
    </button>
  )
}
