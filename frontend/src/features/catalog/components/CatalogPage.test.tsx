import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { MemoryRouter } from 'react-router-dom'
import { beforeEach, describe, expect, it, vi } from 'vitest'
import { CatalogPage } from './CatalogPage'
import { useCatalog } from '../hooks/useProducts'
import type { ProductPage } from '../api/catalogApi'

vi.mock('../hooks/useProducts')
const mockUseCatalog = vi.mocked(useCatalog)

const emptyPage: ProductPage = { content: [], page: 0, size: 12, totalElements: 0, totalPages: 1 }

function renderAt(url: string) {
  mockUseCatalog.mockReturnValue({ data: emptyPage, isLoading: false, error: null } as any)
  render(
    <MemoryRouter initialEntries={[url]}>
      <CatalogPage />
    </MemoryRouter>,
  )
}

describe('CatalogPage', () => {
  beforeEach(() => mockUseCatalog.mockReset())

  it('maps the shareable URL query into the catalog request', () => {
    renderAt('/?tags=bio&q=Apfel&sort=price,desc&page=2')
    expect(mockUseCatalog).toHaveBeenCalledWith({
      tags: ['bio'],
      q: 'Apfel',
      sort: 'price,desc',
      page: 2,
      size: 12,
    })
  })

  it('writes a toggled filter back into the query (and resets to page 0)', async () => {
    renderAt('/?page=3')
    await userEvent.click(screen.getByLabelText('Nur Vegan'))
    expect(mockUseCatalog).toHaveBeenLastCalledWith(expect.objectContaining({ tags: ['vegan'], page: 0 }))
  })
})
