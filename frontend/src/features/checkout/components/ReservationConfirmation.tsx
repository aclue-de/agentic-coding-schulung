import { Card } from '@/shared/components/Card'
import { Button } from '@/shared/components/Button'
import type { Reservation } from '../api/slotsApi'

interface Props {
  reservation: Reservation
  onDone: () => void
}

const dateFormat = new Intl.DateTimeFormat('de-DE', {
  weekday: 'long',
  day: '2-digit',
  month: 'long',
  hour: '2-digit',
  minute: '2-digit',
})
const timeFormat = new Intl.DateTimeFormat('de-DE', { hour: '2-digit', minute: '2-digit' })

// Success view after a slot has been reserved.
export function ReservationConfirmation({ reservation, onDone }: Props) {
  const start = new Date(reservation.startsAt)
  const end = new Date(reservation.endsAt)

  return (
    <Card>
      <div className="reservation-confirmation">
        <h2 className="reservation-confirmation__title">Abholung reserviert ✓</h2>
        <p>
          Dein Abholfenster:{' '}
          <strong>
            {dateFormat.format(start)}–{timeFormat.format(end)} Uhr
          </strong>
          .
        </p>
        <Button className="btn reservation-confirmation__done" onClick={onDone}>
          Zurück zum Katalog
        </Button>
      </div>
    </Card>
  )
}
