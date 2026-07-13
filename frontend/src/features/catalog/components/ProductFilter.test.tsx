import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { describe, expect, it, vi } from 'vitest'
import { ProductFilter } from './ProductFilter'

/** Renders the controlled ProductFilter with sensible defaults; overrides replace individual props. */
function renderFilter(overrides: Partial<Parameters<typeof ProductFilter>[0]> = {}) {
  const props = {
    q: '',
    onQChange: vi.fn(),
    bioOnly: false,
    onBioOnlyChange: vi.fn(),
    veganOnly: false,
    onVeganOnlyChange: vi.fn(),
    sort: 'name,asc',
    onSortChange: vi.fn(),
    ...overrides,
  }
  render(<ProductFilter {...props} />)
  return props
}

describe('ProductFilter', () => {
  it('reflects veganOnly=true as a checked box', () => {
    renderFilter({ veganOnly: true })
    expect(screen.getByLabelText('Nur Vegan')).toBeChecked()
  })

  it('reports enabling the vegan filter', async () => {
    const props = renderFilter({ veganOnly: false })
    await userEvent.click(screen.getByLabelText('Nur Vegan'))
    expect(props.onVeganOnlyChange).toHaveBeenCalledWith(true)
  })

  it('reports enabling the bio filter independently of vegan', async () => {
    const props = renderFilter()
    await userEvent.click(screen.getByLabelText('Nur Bio'))
    expect(props.onBioOnlyChange).toHaveBeenCalledWith(true)
    expect(props.onVeganOnlyChange).not.toHaveBeenCalled()
  })

  it('reports a search term', async () => {
    const props = renderFilter()
    await userEvent.type(screen.getByLabelText('Produkte suchen'), 'Bio')
    expect(props.onQChange).toHaveBeenCalled()
  })

  it('reports a sort change', async () => {
    const props = renderFilter()
    await userEvent.selectOptions(screen.getByRole('combobox'), 'price,desc')
    expect(props.onSortChange).toHaveBeenCalledWith('price,desc')
  })
})
