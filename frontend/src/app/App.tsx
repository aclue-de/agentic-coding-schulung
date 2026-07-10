import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { CartProvider } from '@/shared/cart/CartContext'
import { AppHeader } from './AppHeader'
import { CatalogPage } from '@/features/catalog/components/CatalogPage'
import { CheckoutPage } from '@/features/checkout/components/CheckoutPage'

// Central QueryClient (TanStack Query) for all server state.
const queryClient = new QueryClient()

export function App() {
  return (
    <QueryClientProvider client={queryClient}>
      <CartProvider>
        <BrowserRouter>
          <AppHeader />
          <div className="app-content">
            <Routes>
              <Route path="/" element={<Navigate to="/catalog" replace />} />
              <Route path="/catalog" element={<CatalogPage />} />
              <Route path="/checkout" element={<CheckoutPage />} />
            </Routes>
          </div>
        </BrowserRouter>
      </CartProvider>
    </QueryClientProvider>
  )
}
