# Test plan

## Goal

Check that a visitor to Automation Exercise can find products and manage a cart, and that the public practice API behaves as its documentation says.

## In scope

- Login errors
- Product list, search and details
- Cart quantity, total and removal
- API: products, brands, search and verify login

## Out of scope

- Payment, account creation and the contact form
- Load testing and security testing, because this is a shared public site

## Approach

| Type | How |
| --- | --- |
| Functional UI | Selenium with page objects, one new browser per test |
| API | Java HttpClient, checking the response code in the body and the data |
| Negative and boundary | Wrong login, bad email, no search match, missing parameter, negative quantity |
| Regression | The full suite runs on every push to `main` |

## Priorities

1. Cart, because errors there change what a customer pays
2. Search and product pages
3. Login errors
4. API

## Pass and fail rules

- The regression suite must pass in full.
- Tests for open bugs check the correct behaviour. They are kept in a separate suite and fail until the bug is fixed.

## Risks

| Risk | What is done |
| --- | --- |
| Adverts cover buttons | Advert hosts are blocked in the test browser |
| The site is shared and can change | Tests avoid fixed product counts |
| The site can be slow | Tests wait for elements instead of using fixed pauses |
