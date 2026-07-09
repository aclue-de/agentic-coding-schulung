interface Props {
  bioOnly: boolean
  onBioOnlyChange: (value: boolean) => void
}

// Issue #10: Like "Nur Bio", a "Nur Vegan" filter is missing (intentionally left open).
export function ProductFilter({ bioOnly, onBioOnlyChange }: Props) {
  return (
    <div className="product-filter">
      <label>
        <input
          type="checkbox"
          checked={bioOnly}
          onChange={(e) => onBioOnlyChange(e.target.checked)}
        />
        Nur Bio
      </label>
    </div>
  )
}
