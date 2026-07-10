import { useState } from 'react'
import { useProducts } from '../hooks/useProducts'
import { ProductList } from './ProductList'
import { ProductFilter } from './ProductFilter'
import { Spinner } from '@/shared/components/Spinner'

export function CatalogPage() {
  const [bioOnly, setBioOnly] = useState(false)
  const [veganOnly, setVeganOnly] = useState(false)
  const { data, isLoading, error } = useProducts(true)

  const products = (data ?? []).filter(
    (p) => (!bioOnly || p.tags.includes('bio')) && (!veganOnly || p.tags.includes('vegan')),
  )

  return (
    <main>
      <h1>Katalog</h1>
      <ProductFilter
        bioOnly={bioOnly}
        onBioOnlyChange={setBioOnly}
        veganOnly={veganOnly}
        onVeganOnlyChange={setVeganOnly}
      />
      {isLoading && <Spinner />}
      {error && <p role="alert">Produkte konnten nicht geladen werden.</p>}
      {!isLoading && !error && <ProductList products={products} />}
    </main>
  )
}
