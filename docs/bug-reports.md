# Bug reports

Found on 29 December 2026 in Chrome on https://automationexercise.com.

## BUG-01: The cart accepts a negative quantity and shows a negative total

**Severity:** High. **Priority:** High. **Test case:** TC-15

**Steps**

1. Open https://automationexercise.com/product_details/1 (Blue Top, Rs. 500).
2. Type `-5` in the quantity box.
3. Click "Add to cart".
4. Open the cart.

**Expected:** The quantity is rejected with a message, and nothing is added.

**Actual:** The page says "Your product has been added to cart." The cart shows a total of Rs. -2500.

**Likely cause:** The quantity box has a minimum of 1, but the value is not checked when the button is clicked or when the server receives it.

**Suggested fix:** Check the quantity on the server and show a message on the page.

## BUG-02: API errors are sent with HTTP status 200

**Severity:** Medium. **Priority:** Medium. **Test case:** TC-16

**Steps**

1. Send a POST request to `/api/productsList`.
2. Compare the HTTP status with `responseCode` in the body.

**Expected:** The HTTP status is 405, the same as the body.

**Actual:** The HTTP status is 200. The body says 405, "This request method is not supported."

**Also seen on:** PUT `/api/brandsList`, DELETE `/api/verifyLogin`, and POST `/api/searchProduct` without its parameter (400 in the body).

**Effect:** Tools that check only the HTTP status treat these errors as success.

**Note:** The site's API documentation should be checked with the owner, as this may be a design choice.

## BUG-03: The brands API repeats the same brands

**Severity:** Low. **Priority:** Low. **Test case:** TC-17

**Steps**

1. Send a GET request to `/api/brandsList`.
2. Count the rows and the different brand names.

**Expected:** One row for each brand. The website's brand menu shows 8.

**Actual:** 34 rows for 8 brands. The number of rows equals the number of products.
