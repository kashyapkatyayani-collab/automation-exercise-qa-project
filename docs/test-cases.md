# Test cases

All 17 cases are automated. Expected results describe the correct behaviour.

| ID | Area | Steps | Expected result | Bug |
| --- | --- | --- | --- | --- |
| TC-01 | Login | Log in with an unregistered email | "Your email or password is incorrect!" is shown | |
| TC-02 | Login | Log in with `not-an-email` | The form is not sent | |
| TC-03 | Products | Open the products page | Products are listed | |
| TC-04 | Search | Search for "Blue Top" | Blue Top is in the results | |
| TC-05 | Search | Search for "zzzqa" | No products are shown | |
| TC-06 | Products | Open the details page of product 1 | The name is Blue Top | |
| TC-07 | Cart | Add 3 Blue Tops at Rs. 500 | Quantity is 3 and total is Rs. 1500 | |
| TC-08 | Cart | Add one item, then remove it | "Cart is empty" is shown | |
| TC-09 | API | GET `/productsList` | Response code 200 with products | |
| TC-10 | API | POST `/productsList` | Response code 405 | |
| TC-11 | API | POST `/searchProduct` with "top" | Response code 200 with products | |
| TC-12 | API | POST `/searchProduct` with "zzzqa" | An empty product list | |
| TC-13 | API | POST `/searchProduct` with no parameter | Response code 400 | |
| TC-14 | API | DELETE `/verifyLogin` | Response code 405 | |
| TC-15 | Cart | Add a product with quantity -5 | The quantity is rejected | BUG-01 |
| TC-16 | API | POST `/productsList` and read the HTTP status | The HTTP status matches the code in the body | BUG-02 |
| TC-17 | API | GET `/brandsList` | Each brand appears once | BUG-03 |
