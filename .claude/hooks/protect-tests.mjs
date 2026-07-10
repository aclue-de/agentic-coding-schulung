// PreToolUse hook — TDD guard: blocks Edit/Write on test files so the agent must fix the
// production code, not "make the test pass". Windows-safe (Node, no bash/jq). Reads the tool
// event as JSON from stdin, emits a permission decision as JSON on stdout.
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
  const path = event?.tool_input?.file_path ?? ''
  const isTest = path.includes('/src/test/') || path.includes('\\src\\test\\')
  if (isTest) {
    process.stdout.write(
      JSON.stringify({
        hookSpecificOutput: {
          hookEventName: 'PreToolUse',
          permissionDecision: 'deny',
          permissionDecisionReason:
            'Tests sind im TDD-Modus schreibgeschützt. Repariere den Produktivcode, nicht den Test.',
        },
      }),
    )
  }
  process.exit(0)
})
