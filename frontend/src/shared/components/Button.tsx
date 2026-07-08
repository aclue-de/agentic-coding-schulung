import type { ButtonHTMLAttributes } from 'react'

// Generischer, wiederverwendbarer Button ohne Fachbezug.
export function Button({ children, ...props }: ButtonHTMLAttributes<HTMLButtonElement>) {
  return (
    <button className="btn" {...props}>
      {children}
    </button>
  )
}
