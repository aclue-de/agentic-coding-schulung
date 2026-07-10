import { apiClient } from '@/shared/api/apiClient'
import type { QuoteItem } from './checkoutApi'

// Mirror the backend's reply contracts (single source of truth at the API boundary).
export interface Slot {
  id: number
  startsAt: string // ISO-8601 instant
  endsAt: string
  capacity: number
  remainingCapacity: number
}

export interface Reservation {
  id: number
  slotId: number
  startsAt: string
  endsAt: string
  remainingCapacity: number
}

// Upcoming pickup slots with their remaining capacity.
export function fetchSlots(): Promise<Slot[]> {
  return apiClient.get<Slot[]>('/slots')
}

// Reserves a slot for the given cart lines; the backend persists the cart and returns the reservation.
export function createReservation(slotId: number, items: QuoteItem[]): Promise<Reservation> {
  return apiClient.post<Reservation>('/reservations', { slotId, items })
}
