// Registers jest-dom matchers (toBeInTheDocument, toBeChecked, …) for Vitest's expect,
// and unmounts rendered components after each test (Testing-Library does not auto-clean
// unless Vitest `globals` is on).
import '@testing-library/jest-dom/vitest'
import { cleanup } from '@testing-library/react'
import { afterEach } from 'vitest'

afterEach(() => {
  cleanup()
})
