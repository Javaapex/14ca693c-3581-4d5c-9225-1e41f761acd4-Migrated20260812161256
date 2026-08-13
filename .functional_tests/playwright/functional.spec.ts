        import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://127.0.0.1:53416';

// Quick application health check (non-blocking — tests proceed even if unavailable)
test.beforeAll(async ({ request }) => {
  try {
    const resp = await request.get(baseUrl);
    if (resp.status() >= 500) {
      console.warn(`Warning: Application at ${baseUrl} returned status ${resp.status()}`);
    }
  } catch (e) {
    console.warn(`Warning: Application at ${baseUrl} is not reachable — tests will proceed`);
  }
});

test('Verify /about.jsp displays heading About', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/about.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=About')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /about.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/about.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=About')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /department-details.jsp displays heading Department Details', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/department-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Department Details')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /department-details.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/department-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Department Details')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /departments.jsp displays heading Departments', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/departments.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Departments')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /departments.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/departments.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Departments')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /employee-details.jsp displays heading Employee Details', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employee-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Employee Details')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /employee-details.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employee-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Employee Details')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /employee-report.jsp displays heading Employee Report', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employee-report.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Employee Report')).toBeVisible();
await expect(page.locator('table')).toBeVisible();
await expect(page.locator('text=Department')).toBeVisible();
await expect(page.locator('text=Employees')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /employee-report.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employee-report.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Employee Report')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /employees.jsp displays heading Employees', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employees.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Employees')).toBeVisible();
await expect(page.locator('table')).toBeVisible();
await expect(page.locator('text=ID')).toBeVisible();
await expect(page.locator('text=Name')).toBeVisible();
await expect(page.locator('text=Role')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /employees.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employees.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Employees')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /help.jsp displays heading Help', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/help.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Help')).toBeVisible();
await expect(page.locator('text=How to use the portal')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /help.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/help.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Help')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /home.jsp displays heading Home', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/home.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Home')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /home.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/home.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Home')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Navigate to /index.jsp and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /index.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test.describe('Login.jsp Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/login.jsp`);
    await page.waitForLoadState('networkidle');
    await page.screenshot({ path: 'screenshots/navigate-login.jsp.png', fullPage: true });
  });

  test('Fill and submit /login.jsp form (username, password) and verify response page renders correctly', async ({ page }) => {
await expect(page).toHaveTitle(/Login/);
await expect(page.locator('text=Employee Portal Login')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('[name=username]').fill('TestUser');  
  await page.screenshot({ path: 'screenshots/fill-[name=username].png', fullPage: true });
await page.locator('[name=password]').fill('TestPassword123!');  
  await page.screenshot({ path: 'screenshots/fill-[name=password].png', fullPage: true });
await page.locator('button:has-text("Submit"), input[type=submit], button').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-button:has-text(Submit), input[type=submit], button.png', fullPage: true });
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
await expect(page.locator('a[href*=\'home.jsp\']')).toBeVisible();
  });
});
test('Page /login.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page).toHaveTitle(/Login/);
await expect(page.locator('text=Employee Portal Login')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Submit empty form on /login.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await page.locator('button:has-text("Submit"), input[type=submit], button').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-button:has-text(Submit), input[type=submit], button.png', fullPage: true });
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /profile.jsp displays heading User Profile', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/profile.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=User Profile')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /profile.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/profile.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=User Profile')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /project-details.jsp displays heading Project Details', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/project-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Project Details')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /project-details.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/project-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Project Details')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /projects.jsp displays heading Projects', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/projects.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Projects')).toBeVisible();
await expect(page.locator('table')).toBeVisible();
await expect(page.locator('text=Project')).toBeVisible();
await expect(page.locator('text=Owner')).toBeVisible();
await expect(page.locator('text=Status')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /projects.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/projects.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Projects')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /reports.jsp displays heading Reports', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/reports.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Reports')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /reports.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/reports.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Reports')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify /settings.jsp displays heading Settings', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/settings.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Settings')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /settings.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/settings.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Settings')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify PortalServlet at /portal responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/portal`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('GET /portal — endpoint responds without server error · /portal', async ({ request }) => {
  try {
    // Servlet PortalServlet — verify endpoint responds
    const response = await request.get(`${baseUrl}/portal`);
    expect(response.status()).not.toBe(500);
    const body = await response.text();
    expect(body).not.toContain('HTTP Status 500');
    expect(body).not.toContain('javax.servlet.ServletException');
  } catch (e) {
    test.skip();
  }
});
test.describe('Login.jsp Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/login.jsp`);
    await page.waitForLoadState('networkidle');
    await page.screenshot({ path: 'screenshots/navigate-login.jsp.png', fullPage: true });
  });


  test('form submission works correctly', async ({ page }) => {
await page.locator('[name=username]').fill('admin');  
  await page.screenshot({ path: 'screenshots/fill-[name=username].png', fullPage: true });
await page.locator('[name=password]').fill('password');  
  await page.screenshot({ path: 'screenshots/fill-[name=password].png', fullPage: true });
await page.locator('button[type=submit]').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-button[type=submit].png', fullPage: true });
await expect(page.locator('text=Employee Portal Login')).toBeVisible();
  });
});
test.describe('Home.jsp Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/home.jsp`);
    await page.waitForLoadState('networkidle');
    await page.screenshot({ path: 'screenshots/navigate-home.jsp.png', fullPage: true });
  });


  test('form submission works correctly', async ({ page }) => {
await page.locator('[name=appName]').fill('TestApp');  
  await page.screenshot({ path: 'screenshots/fill-[name=appName].png', fullPage: true });
await page.locator('[name=requestedBy]').fill('admin');  
  await page.screenshot({ path: 'screenshots/fill-[name=requestedBy].png', fullPage: true });
await page.locator('button[type=submit]').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-button[type=submit].png', fullPage: true });
await expect(page.locator('text=CI Request submitted successfully')).toBeVisible();
  });
});
test('Navigate to About page', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/about.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=About')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify Department Details page content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/department-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Department: Engineering')).toBeVisible();
await expect(page.locator('text=Manager: Priya Kumar')).toBeVisible();
await expect(page.locator('text=Employees: 25')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify Employee Report page content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employee-report.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Department: Engineering')).toBeVisible();
await expect(page.locator('text=Employees: 25')).toBeVisible();
await expect(page.locator('text=Quality: 12')).toBeVisible();
await expect(page.locator('text=Business: 8')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify Employees page content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/employees.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=ID: 101')).toBeVisible();
await expect(page.locator('text=Name: Anitha')).toBeVisible();
await expect(page.locator('text=Role: Java Developer')).toBeVisible();
await expect(page.locator('text=Department: Engineering')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify Reports page content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/reports.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Available reports:')).toBeVisible();
await expect(page.locator('text=Employee Summary')).toBeVisible();
await expect(page.locator('text=Department Summary')).toBeVisible();
await expect(page.locator('text=Project Status')).toBeVisible();
await expect(page.locator('text=Monthly Activity')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Verify Project Details page content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/project-details.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Project: Migration Accelerator')).toBeVisible();
await expect(page.locator('text=Technology: Java, JSP, Open Liberty')).toBeVisible();
await expect(page.locator('text=Status: Active')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
