import { Button } from '@/shared/components/Button'

interface Props {
  page: number
  totalPages: number
  onPageChange: (page: number) => void
}

// Simple prev/next pager. Hidden when there is only one page.
export function Pager({ page, totalPages, onPageChange }: Props) {
  if (totalPages <= 1) return null
  return (
    <div className="pager">
      <Button className="btn" onClick={() => onPageChange(page - 1)} disabled={page <= 0}>
        Zurück
      </Button>
      <span className="pager__status">
        Seite {page + 1} von {totalPages}
      </span>
      <Button className="btn" onClick={() => onPageChange(page + 1)} disabled={page >= totalPages - 1}>
        Weiter
      </Button>
    </div>
  )
}
