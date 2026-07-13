import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { beforeEach, describe, expect, it, vi } from 'vitest'
import { SlotPicker } from './SlotPicker'
import { useSlots } from '../hooks/useSlots'
import type { Slot } from '../api/slotsApi'

vi.mock('../hooks/useSlots')
const mockUseSlots = vi.mocked(useSlots)

function slot(overrides: Partial<Slot> = {}): Slot {
  return {
    id: 1,
    startsAt: '2027-03-01T09:00:00Z',
    endsAt: '2027-03-01T11:00:00Z',
    capacity: 5,
    remainingCapacity: 5,
    ...overrides,
  }
}

// The component only reads data/isLoading/error from the query result.
function slotsState(state: { data?: Slot[]; isLoading: boolean; error: unknown }) {
  mockUseSlots.mockReturnValue(state as any)
}

describe('SlotPicker', () => {
  beforeEach(() => mockUseSlots.mockReset())

  it('shows no list while loading', () => {
    slotsState({ data: undefined, isLoading: true, error: null })
    render(<SlotPicker onReserve={vi.fn()} reserving={false} />)
    expect(screen.queryByText('Abholfenster wählen')).not.toBeInTheDocument()
  })

  it('shows an error when slots fail to load', () => {
    slotsState({ data: undefined, isLoading: false, error: new Error('boom') })
    render(<SlotPicker onReserve={vi.fn()} reserving={false} />)
    expect(screen.getByRole('alert')).toHaveTextContent('Abholfenster konnten nicht geladen werden')
  })

  it('shows an empty state when there are no slots', () => {
    slotsState({ data: [], isLoading: false, error: null })
    render(<SlotPicker onReserve={vi.fn()} reserving={false} />)
    expect(screen.getByText(/keine Abholfenster verfügbar/)).toBeInTheDocument()
  })

  it('lets the user select a slot and reserve it', async () => {
    slotsState({ data: [slot({ id: 42, remainingCapacity: 5 })], isLoading: false, error: null })
    const onReserve = vi.fn()
    render(<SlotPicker onReserve={onReserve} reserving={false} />)

    expect(screen.getByRole('button', { name: 'Abholung reservieren' })).toBeDisabled()

    // The slot card's accessible name contains "noch 5 frei" (time text is timezone-dependent, so not asserted).
    await userEvent.click(screen.getByRole('button', { name: /noch 5 frei/ }))

    const confirm = screen.getByRole('button', { name: 'Abholung reservieren' })
    expect(confirm).toBeEnabled()
    await userEvent.click(confirm)
    expect(onReserve).toHaveBeenCalledWith(42)
  })
})
