# TaskForge — Week 1 (Tasks in the Console)

Console-based Java task tracker built for Week 1 of the SkillMe Java / Spring Boot internship.

## Features
- Add tasks with auto-incremented IDs, title, priority (`HIGH`, `MEDIUM`, `LOW`), and optional due date (`YYYY-MM-DD`).
- List tasks sorted with incomplete tasks first, followed by completed (`[DONE] ✓`) tasks.
- Mark tasks as completed with safe handling for non-existent IDs and already-completed tasks.
- Stretch feature: filter incomplete tasks due today or overdue.

## How to Compile and Run

From the project root directory (`TaskForge-Week1`):

```bash
javac -d out src/*.java
java -cp out Main

---

### 4. Pre-Submission Checklist & How to Stand Out

* **Add at least 3 tasks** (for example, `HIGH`, `MEDIUM`, and `LOW` priorities) and verify `2) List tasks` displays them cleanly.
* **Complete a task** (`3) Complete task`) and re-run `2) List tasks` to confirm incomplete tasks appear first and completed ones show `[DONE] ✓`.
* **Test edge cases**:
  * Try completing a non-existent ID (such as `99`) and confirm it prints a clear error message instead of throwing an exception.
  * Try completing the **same task ID twice** and confirm it prints an informative status message rather than crashing.
* **Push to GitHub** with `src/Task.java`, `src/TaskList.java`, `src/Main.java`, and `README.md`.
* **Post on LinkedIn with your GitHub link inside the post**, tag `@SkillMe`, attach a short 30–60 second screen recording or 2–3 clear terminal screenshots showing your test runs, and paste the LinkedIn post link on your SkillMe dashboard.

Once you run and test this in VS Code or your terminal, share any compiler/runtime output or let me know if you want to refine anything before pushing to GitHub.
