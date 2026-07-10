import { useSearchParams } from 'react-router-dom'
import { Spinner } from '@/shared/components/Spinner'
import { useCatalog } from '../hooks/useProducts'
import type { CatalogQuery } from '../api/catalogApi'
import { ProductList } from './ProductList'
import { ProductFilter } from './ProductFilter'
import { Pager } from './Pager'

const PAGE_SIZE = 12
const DEFAULT_SORT = 'name,asc'

// The URL query string is the single source of truth for the catalog view — so it is shareable.
function queryFromParams(params: URLSearchParams): CatalogQuery {
  return {
    tags: params.getAll('tags'),
    q: params.get('q') ?? '',
    sort: params.get('sort') ?? DEFAULT_SORT,
    page: Math.max(0, Number(params.get('page') ?? 0)),
    size: PAGE_SIZE,
  }
}

export function CatalogPage() {
  const [searchParams, setSearchParams] = useSearchParams()
  const query = queryFromParams(searchParams)
  const { data, isLoading, error } = useCatalog(query)

  // Write a (partial) new query back into the URL. Filter/sort changes reset to page 0.
  function apply(patch: Partial<CatalogQuery>, resetPage = true) {
    const next = { ...query, ...patch }
    const params = new URLSearchParams()
    next.tags.forEach((tag) => params.append('tags', tag))
    if (next.q) params.set('q', next.q)
    if (next.sort !== DEFAULT_SORT) params.set('sort', next.sort)
    const page = resetPage ? 0 : next.page
    if (page > 0) params.set('page', String(page))
    setSearchParams(params, { replace: true })
  }

  function toggleTag(tag: string, on: boolean) {
    apply({ tags: on ? [...query.tags, tag] : query.tags.filter((t) => t !== tag) })
  }

  return (
    <main>
      <h1>Katalog</h1>
      <ProductFilter
        q={query.q}
        onQChange={(q) => apply({ q })}
        bioOnly={query.tags.includes('bio')}
        onBioOnlyChange={(on) => toggleTag('bio', on)}
        veganOnly={query.tags.includes('vegan')}
        onVeganOnlyChange={(on) => toggleTag('vegan', on)}
        sort={query.sort}
        onSortChange={(sort) => apply({ sort })}
      />
      {isLoading && <Spinner />}
      {error && <p role="alert">Produkte konnten nicht geladen werden.</p>}
      {data && (
        <>
          <ProductList products={data.content} />
          <Pager page={data.page} totalPages={data.totalPages} onPageChange={(page) => apply({ page }, false)} />
        </>
      )}
    </main>
  )
}
