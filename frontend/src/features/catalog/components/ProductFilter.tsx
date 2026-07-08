interface Props {
  bioOnly: boolean
  onBioOnlyChange: (value: boolean) => void
}

// Issue #10: Analog zu "Nur Bio" fehlt ein "Nur Vegan"-Filter (bewusst offen gelassen).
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
