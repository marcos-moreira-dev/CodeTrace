import { defineConfig } from '@playwright/test';

export default defineConfig({
  testDir: '_pruebas',
  testMatch: '**/*.spec.ts',
  timeout: 30000,
  use: { baseURL: 'http://127.0.0.1:4200', browserName: 'chromium' },
  webServer: {
    command: 'npm start -- --port 4200',
    url: 'http://127.0.0.1:4200',
    timeout: 120000,
    reuseExistingServer: false,
  },
});
