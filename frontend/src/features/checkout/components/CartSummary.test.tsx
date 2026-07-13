import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { describe, expect, it, vi } from 'vitest'
import { CartSummary } from './CartSummary'
import type { Quote } from '../api/checkoutApi'

function makeQuote(overrides: Partial<Quote> = {}): Quote {
  return {
    lines: [],
    vatGroups: [{ ratePercent: 7, vatCents: 166 }],
    subtotalCents: 2670,
    discountCents: 134,
    totalCents: 2536,
    minOrderCents: 1000,
    ...overrides,
  }
}

describe('CartSummary', () => {
  it('lists the included VAT per rate ("darin enthalten")', () => {
    render(
      <CartSummary
        quote={makeQuote({ vatGroups: [{ ratePercent: 7, vatCents: 166 }, { ratePercent: 19, vatCents: 40 }] })}
        onClear={vi.fn()}
        onProceed={vi.fn()}
      />,
    )
    expect(screen.getByText('darin enthalten')).toBeInTheDocument()
    expect(screen.getByText('7 % MwSt')).toBeInTheDocument()
    expect(screen.getByText('19 % MwSt')).toBeInTheDocument()
  })

  it('shows the staggered-discount row only when a discount applies', () => {
    const { rerender } = render(
      <CartSummary quote={makeQuote({ discountCents: 134 })} onClear={vi.fn()} onProceed={vi.fn()} />,
    )
    expect(screen.getByText('Staffelrabatt')).toBeInTheDocument()

    rerender(<CartSummary quote={makeQuote({ discountCents: 0 })} onClear={vi.fn()} onProceed={vi.fn()} />)
    expect(screen.queryByText('Staffelrabatt')).not.toBeInTheDocument()
  })

  it('blocks "Weiter zur Abholung" below the minimum order value', () => {
    render(<CartSummary quote={makeQuote({ totalCents: 500, minOrderCents: 1000 })} onClear={vi.fn()} onProceed={vi.fn()} />)
    expect(screen.getByRole('button', { name: 'Weiter zur Abholung' })).toBeDisabled()
    expect(screen.getByText(/Mindestbestellwert/)).toBeInTheDocument()
  })

  it('allows proceeding at exactly the minimum (inclusive boundary)', () => {
    render(<CartSummary quote={makeQuote({ totalCents: 1000, minOrderCents: 1000 })} onClear={vi.fn()} onProceed={vi.fn()} />)
    expect(screen.getByRole('button', { name: 'Weiter zur Abholung' })).toBeEnabled()
  })

  it('fires onProceed and onClear', async () => {
    const onProceed = vi.fn()
    const onClear = vi.fn()
    render(<CartSummary quote={makeQuote({ totalCents: 2536 })} onClear={onClear} onProceed={onProceed} />)

    await userEvent.click(screen.getByRole('button', { name: 'Weiter zur Abholung' }))
    await userEvent.click(screen.getByRole('button', { name: 'Warenkorb leeren' }))

    expect(onProceed).toHaveBeenCalledOnce()
    expect(onClear).toHaveBeenCalledOnce()
  })
})
