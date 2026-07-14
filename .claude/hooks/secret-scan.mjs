// PostToolUse hook — flags a likely hardcoded secret in a just-edited file. Windows-safe (Node).
// Reads the tool event as JSON from stdin; on a hit, writes a message to stderr and exits 2 so
// the finding is surfaced to the agent. Anchors the "hardcoded secret" exercise (#7).
import { readFileSync } from 'node:fs'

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
    process.exit(0)
  }
  const path = event?.tool_input?.file_path
  if (!path) {
    process.exit(0)
  }
  let content = ''
  try {
    content = readFileSync(path, 'utf8')
  } catch {
    process.exit(0)
  }
  const patterns = [
    /api[_-]?key\s*[=:]\s*["'][A-Za-z0-9_\-]{16,}["']/i,
    /secret\s*[=:]\s*["'][^"']{8,}["']/i,
    /password\s*[=:]\s*["'][^"']{6,}["']/i,
    /AKIA[0-9A-Z]{16}/,
  ]
  if (patterns.some((p) => p.test(content))) {
    process.stderr.write(
      `secret-scan: mögliches hartkodiertes Secret in ${path} — bitte als Env-Variable/Secret externalisieren, nicht committen.\n`,
    )
    process.exit(2)
  }
  process.exit(0)
})
