// PreToolUse hook — TDD guard: blocks Edit/Write on EXISTING test files, so the agent must fix the
// production code instead of weakening the test until it passes. Creating a NEW test is allowed —
// that is the "red" step of TDD, not a way to cheat: a fresh test cannot make a failing one pass.
//
// Windows-safe (Node, no bash/jq). Reads the tool event as JSON from stdin, emits a permission
// decision as JSON on stdout.
import { existsSync } from 'node:fs'

// Backend tests: backend/src/test/java/**/*.java
// Frontend tests: **/*.test.tsx, *.spec.ts, … — NOT src/test/setup.ts, which is vitest config.
const BACKEND_TEST = /[\\/]src[\\/]test[\\/].+\.java$/i
const FRONTEND_TEST = /\.(test|spec)\.(ts|tsx|js|jsx)$/i

const isTestFile = (filePath) => BACKEND_TEST.test(filePath) || FRONTEND_TEST.test(filePath)

let input = ''
process.stdin.setEncoding('utf8')
process.stdin.on('data', (chunk) => {
  input += chunk
})
process.stdin.on('end', () => {
  let event
  try {
    event = JSON.parse(input)
  } catch {
    process.exit(0) // not a tool event we understand → allow
  }
  const filePath = event?.tool_input?.file_path ?? ''

  if (filePath && isTestFile(filePath) && existsSync(filePath)) {
    process.stdout.write(
      JSON.stringify({
        hookSpecificOutput: {
          hookEventName: 'PreToolUse',
          permissionDecision: 'deny',
          permissionDecisionReason:
            'Dieser Test existiert bereits und ist im TDD-Modus schreibgeschützt. ' +
            'Repariere den Produktivcode, nicht den Test. (Einen neuen Test anzulegen ist erlaubt.)',
        },
      }),
    )
  }
  process.exit(0)
})
