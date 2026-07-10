// App-wide top bar in the brand colour. Product name stays as-is; the claim is German.
export function AppHeader() {
  return (
    <header className="app-header">
      <span className="app-header__brand">MarketBasket</span>
      <span className="app-header__claim">Click &amp; Collect</span>
    </header>
  )
}
