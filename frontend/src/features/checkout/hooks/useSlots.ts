import { useQuery } from '@tanstack/react-query'
import { fetchSlots } from '../api/slotsApi'

// Available pickup slots; refetched after a reservation changes the remaining capacity.
export function useSlots() {
  return useQuery({
    queryKey: ['slots'],
    queryFn: fetchSlots,
  })
}
