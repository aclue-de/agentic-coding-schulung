import { describe, expect, it, vi } from 'vitest'
import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { Button } from './Button'

// Smoke test for the frontend test setup: proves vitest, jsdom, Testing Library and the
// jest-dom matchers are wired up. Button has no domain logic, so this test stays valid
// no matter what the exercises change.
describe('Button', () => {
  it('renders its label', () => {
    render(<Button>In den Warenkorb</Button>)

    expect(screen.getByRole('button', { name: 'In den Warenkorb' })).toBeInTheDocument()
  })

  it('calls onClick when clicked', async () => {
    const onClick = vi.fn()
    render(<Button onClick={onClick}>In den Warenkorb</Button>)

    await userEvent.click(screen.getByRole('button', { name: 'In den Warenkorb' }))

    expect(onClick).toHaveBeenCalledOnce()
  })

  it('does not call onClick when disabled', async () => {
    const onClick = vi.fn()
    render(
      <Button onClick={onClick} disabled>
        In den Warenkorb
      </Button>,
    )

    await userEvent.click(screen.getByRole('button', { name: 'In den Warenkorb' }))

    expect(onClick).not.toHaveBeenCalled()
  })
})
