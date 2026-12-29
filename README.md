# Automation Exercise QA Project

A testing project for [Automation Exercise](https://automationexercise.com), a public demo shop made for testing practice. It covers a test plan, manual test cases, bug reports, and automated UI and API tests.

![Tests](https://github.com/kashyapkatyayani-collab/automation-exercise-qa-project/actions/workflows/tests.yml/badge.svg)

## Main finding

The product page accepts a negative quantity. Adding -5 of a Rs. 500 item gives a cart total of **Rs. -2500**. See [BUG-01](docs/bug-reports.md).

## What is here

| Item | Where |
| --- | --- |
| Test plan | [docs/test-plan.md](docs/test-plan.md) |
| 17 test cases | [docs/test-cases.md](docs/test-cases.md) |
| 3 bug reports | [docs/bug-reports.md](docs/bug-reports.md) |
| UI tests (Selenium, page objects) | `src/test/java/com/katyayani/qa` |
| API tests (Java HttpClient) | `ApiTest.java` |
| Automatic test runs | [.github/workflows/tests.yml](.github/workflows/tests.yml) |

## Tools

Java 17, Selenium WebDriver, TestNG, Maven, GitHub Actions, Claude AI

## Run it

You need Java 17, Maven and Chrome.

```
mvn test
```

To watch the browser, add `-Dheadless=false`.

To run the tests for the open bugs, which fail until the site fixes them:

```
mvn test -Dsuite=known-defects.xml
```

## How AI was used

This project was built with Claude AI, which wrote the test code and documents and checked the site's behaviour in a browser.

## Other testing work

This project uses a public demo site. In my job as a QA Engineer at Abould I have worked on more than 15 web and mobile projects for startup clients. One of them is MPRAR, a workforce management platform, where I have tested:

- **BOLT:** checking client requirements on the staging website
- **Pulse:** the HR platform
- **TimeWorks:** timesheets and payroll
- **MPRAR mobile app**

This repository contains no client code, data or bug reports.

## Author

Dr. Katyayani Kashyap, QA Engineer. [LinkedIn](https://www.linkedin.com/in/dr-katyayani-kashyap-1b543058)
