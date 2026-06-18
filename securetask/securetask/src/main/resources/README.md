# SecureTask — Phase 7 Templates (Modern UI)

Drop these into your Spring Boot project under `src/main/resources/`.

## File mapping

```
static/css/style.css          → src/main/resources/static/css/style.css
templates/auth/login.html     → src/main/resources/templates/auth/login.html
templates/auth/register.html  → src/main/resources/templates/auth/register.html
templates/tasks/list.html     → src/main/resources/templates/tasks/list.html
templates/tasks/form.html     → src/main/resources/templates/tasks/form.html
templates/admin/dashboard.html→ src/main/resources/templates/admin/dashboard.html
templates/admin/audit-log.html→ src/main/resources/templates/admin/audit-log.html
templates/admin/tasks.html    → src/main/resources/templates/admin/tasks.html
templates/error/403.html      → src/main/resources/templates/error/403.html
templates/error/500.html      → src/main/resources/templates/error/500.html
```

## Controller change needed for dashboard

In `AdminController.java`, change the `dashboard()` return value:
```java
@GetMapping
public String dashboard(Model model) {
    model.addAttribute("totalTasks", taskRepository.count());
    model.addAttribute("totalUsers", userRepository.count());
    return "admin/dashboard";   // ← was "admin/dashboard" — no change needed
}
```

## UI features included
- Dark sidebar (matching Event Management zip)
- Indigo accent color (#4f46e5)
- Role badge in topbar (Admin / User)
- XSS-safe: all user data uses th:text (never th:utext)
- CSRF auto-inserted by Thymeleaf on all POST forms
- Responsive: sidebar hidden on mobile
