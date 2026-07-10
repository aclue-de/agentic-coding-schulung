import { useMemo, useState } from 'react'
import { Card } from '@/shared/components/Card'
import { Button } from '@/shared/components/Button'
import { Spinner } from '@/shared/components/Spinner'
import { useSlots } from '../hooks/useSlots'
import { SlotCard } from './SlotCard'
import type { Slot } from '../api/slotsApi'

interface Props {
  onReserve: (slotId: number) => void
  reserving: boolean
  error?: string
}

const dayFormat = new Intl.DateTimeFormat('de-DE', { weekday: 'long', day: '2-digit', month: 'long' })

function groupByDay(slots: Slot[]): [string, Slot[]][] {
  const groups = new Map<string, Slot[]>()
  for (const slot of slots) {
    const day = dayFormat.format(new Date(slot.startsAt))
    const list = groups.get(day) ?? []
    list.push(slot)
    groups.set(day, list)
  }
  return [...groups.entries()]
}

// Lists upcoming pickup windows grouped by day and lets the user pick one to reserve.
export function SlotPicker({ onReserve, reserving, error }: Props) {
  const { data, isLoading, error: loadError } = useSlots()
  const [selectedId, setSelectedId] = useState<number | null>(null)

  const days = useMemo(() => groupByDay(data ?? []), [data])

  if (isLoading) return <Spinner />
  if (loadError) return <p role="alert">Abholfenster konnten nicht geladen werden.</p>
  if (days.length === 0) return <p>Derzeit sind keine Abholfenster verfügbar.</p>

  return (
    <Card>
      <div className="slot-picker">
        <h2 className="slot-picker__title">Abholfenster wählen</h2>

        {days.map(([day, slots]) => (
          <div key={day} className="slot-picker__day">
            <h3 className="slot-picker__day-label">{day}</h3>
            <div className="slot-picker__grid">
              {slots.map((slot) => (
                <SlotCard
                  key={slot.id}
                  slot={slot}
                  selected={selectedId === slot.id}
                  onSelect={() => setSelectedId(slot.id)}
                />
              ))}
            </div>
          </div>
        ))}

        {error && (
          <p role="alert" className="slot-picker__error">
            {error}
          </p>
        )}

        <Button
          className="btn slot-picker__confirm"
          onClick={() => selectedId !== null && onReserve(selectedId)}
          disabled={selectedId === null || reserving}
        >
          {reserving ? 'Reserviere…' : 'Abholung reservieren'}
        </Button>
      </div>
    </Card>
  )
}
