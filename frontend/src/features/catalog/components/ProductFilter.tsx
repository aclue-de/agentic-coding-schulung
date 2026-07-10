interface Props {
  bioOnly: boolean
  onBioOnlyChange: (value: boolean) => void
  veganOnly: boolean
  onVeganOnlyChange: (value: boolean) => void
}

export function ProductFilter({ bioOnly, onBioOnlyChange, veganOnly, onVeganOnlyChange }: Props) {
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
      <label>
        <input
          type="checkbox"
          checked={veganOnly}
          onChange={(e) => onVeganOnlyChange(e.target.checked)}
        />
        Nur Vegan
      </label>
    </div>
  )
}
