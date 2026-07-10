interface Props {
  q: string
  onQChange: (value: string) => void
  bioOnly: boolean
  onBioOnlyChange: (value: boolean) => void
  veganOnly: boolean
  onVeganOnlyChange: (value: boolean) => void
  sort: string
  onSortChange: (value: string) => void
}

const SORT_OPTIONS = [
  { value: 'name,asc', label: 'Name A–Z' },
  { value: 'name,desc', label: 'Name Z–A' },
  { value: 'price,asc', label: 'Preis aufsteigend' },
  { value: 'price,desc', label: 'Preis absteigend' },
]

export function ProductFilter({
  q,
  onQChange,
  bioOnly,
  onBioOnlyChange,
  veganOnly,
  onVeganOnlyChange,
  sort,
  onSortChange,
}: Props) {
  return (
    <div className="product-filter">
      <input
        className="product-filter__search"
        type="search"
        placeholder="Produkte suchen…"
        value={q}
        onChange={(e) => onQChange(e.target.value)}
        aria-label="Produkte suchen"
      />
      <label>
        <input type="checkbox" checked={bioOnly} onChange={(e) => onBioOnlyChange(e.target.checked)} />
        Nur Bio
      </label>
      <label>
        <input type="checkbox" checked={veganOnly} onChange={(e) => onVeganOnlyChange(e.target.checked)} />
        Nur Vegan
      </label>
      <label className="product-filter__sort">
        Sortierung
        <select value={sort} onChange={(e) => onSortChange(e.target.value)} aria-label="Sortierung">
          {SORT_OPTIONS.map((option) => (
            <option key={option.value} value={option.value}>
              {option.label}
            </option>
          ))}
        </select>
      </label>
    </div>
  )
}
