import type { ButtonHTMLAttributes } from 'react'

// Generic, reusable button with no domain logic.
export function Button({ children, ...props }: ButtonHTMLAttributes<HTMLButtonElement>) {
  return (
    <button className="btn" {...props}>
      {children}
    </button>
  )
}
