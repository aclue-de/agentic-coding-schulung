import { useMutation, useQueryClient } from '@tanstack/react-query'
import { createReservation, type Reservation } from '../api/slotsApi'
import type { QuoteItem } from '../api/checkoutApi'

interface ReserveVars {
  slotId: number
  items: QuoteItem[]
}

// Reserves a slot for the current cart. On success the slot list is invalidated (capacity changed).
export function useReserve(onReserved?: (reservation: Reservation) => void) {
  const queryClient = useQueryClient()
  return useMutation({
    mutationFn: ({ slotId, items }: ReserveVars) => createReservation(slotId, items),
    onSuccess: (reservation) => {
      queryClient.invalidateQueries({ queryKey: ['slots'] })
      onReserved?.(reservation)
    },
  })
}
