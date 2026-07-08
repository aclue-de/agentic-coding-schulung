import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { CatalogPage } from '@/features/catalog/components/CatalogPage'
import { CheckoutPage } from '@/features/checkout/components/CheckoutPage'

// Zentraler QueryClient (TanStack Query) für den gesamten Server-State.
const queryClient = new QueryClient()

export function App() {
  return (
    <QueryClientProvider client={queryClient}>
      <BrowserRouter>
        <Routes>
          <Route path="/" element={<Navigate to="/catalog" replace />} />
          <Route path="/catalog" element={<CatalogPage />} />
          <Route path="/checkout" element={<CheckoutPage />} />
        </Routes>
      </BrowserRouter>
    </QueryClientProvider>
  )
}
