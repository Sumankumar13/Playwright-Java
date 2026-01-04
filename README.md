# Playwright Java Maven Project

This repository contains a small Playwright-based automation project using Java and Maven.

## Summary

- Java sources and simple navigation/demo code are under `Playwright_Project/src/main/java`.
- The project is built with Maven; the main Maven file for the Playwright project is `Playwright_Project/pom.xml`.

## Prerequisites

- Java 11 or newer installed and `JAVA_HOME` configured
- Maven 3.6+ installed and on your `PATH`

## Build and run tests

From the repository root you can run the Playwright project tests with Maven. Use the `-f` option to point at the Playwright project POM:

```bash
mvn -f Playwright_Project/pom.xml test
```

Run a single test class (replace `NavigateTest` with the class name you want):

```bash
mvn -f Playwright_Project/pom.xml -Dtest=NavigateTest test
```

If browser binaries are not present, the Playwright Java dependency typically downloads them automatically when tests run. If you encounter issues, try rerunning tests or check network access.

## Project structure

- [Playwright_Project/pom.xml](Playwright_Project/pom.xml) — Maven build for the Playwright project
- [Playwright_Project/src/main/java/Automation_Demo/Automation_Demo_Site.java](Playwright_Project/src/main/java/Automation_Demo/Automation_Demo_Site.java)
- [Playwright_Project/src/main/java/NavigateTest/NavigateTest.java](Playwright_Project/src/main/java/NavigateTest/NavigateTest.java)

## Notes and tips

- If you want me to add or modify Java source files or tests, tell me which file (path) and what behavior you expect.
- To run the project from an IDE (IntelliJ/Eclipse), import the `Playwright_Project/pom.xml` as a Maven project and run the tests from the IDE test runner.

## Next steps I can help with

- Add a sample Playwright test or convert `NavigateTest` into a proper JUnit/TestNG test.
- Configure CI (GitHub Actions) to run the tests on push.
- Fix or implement any missing Java code if you point me to the file you want filled in.
git branch -d feature-branch
# force delete if not merged:
git branch -D feature-branchgit branch -d feature-branch
# force delete if not merged:
git branch -D feature-branch