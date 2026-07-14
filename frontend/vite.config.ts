import { defineConfig } from 'vitest/config'
import { loadEnv } from 'vite'
import react from '@vitejs/plugin-react'
import path from 'node:path'

// Dev server + proxy are env-overridable (see .env.example); defaults keep the zero-config local run.
export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd())
  return {
    plugins: [react()],
    resolve: {
      alias: { '@': path.resolve(__dirname, 'src') },
    },
    server: {
      port: Number(env.VITE_DEV_PORT) || 5173,
      // Source bind-mounted from a Windows/macOS host delivers no inotify events into the Linux
      // container, so the native watcher never fires and hot reload silently does nothing.
      // docker-compose.yml sets VITE_USE_POLLING=true; a local run keeps the fast native watcher.
      watch: env.VITE_USE_POLLING === 'true' ? { usePolling: true, interval: 300 } : undefined,
      proxy: {
        '/api': env.VITE_DEV_PROXY_TARGET || 'http://localhost:8081',
      },
    },
    test: {
      environment: 'jsdom',
      setupFiles: './src/test/setup.ts',
    },
  }
})
