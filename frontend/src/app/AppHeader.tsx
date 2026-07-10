import { NavLink } from 'react-router-dom'
import { useCart } from '@/shared/cart/CartContext'

// App-wide top bar in the brand colour. Product name stays as-is; nav labels are German.
export function AppHeader() {
  const { itemCount } = useCart()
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
          Warenkorb{itemCount > 0 ? ` (${itemCount})` : ''}
        </NavLink>
      </nav>
    </header>
  )
}
