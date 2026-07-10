import { NavLink } from 'react-router-dom'

// App-wide top bar in the brand colour. Product name stays as-is; nav labels are German.
export function AppHeader() {
  return (
    <header className="app-header">
      <span className="app-header__brand">MarketBasket</span>
      <span className="app-header__claim">Click &amp; Collect</span>
      <nav className="app-header__nav">
        <NavLink
          to="/catalog"
          className={({ isActive }) => (isActive ? 'app-header__link app-header__link--active' : 'app-header__link')}
        >
          Katalog
        </NavLink>
        <NavLink
          to="/checkout"
          className={({ isActive }) => (isActive ? 'app-header__link app-header__link--active' : 'app-header__link')}
        >
          Warenkorb
        </NavLink>
      </nav>
    </header>
  )
}
