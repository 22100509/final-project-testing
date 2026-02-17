# საფინალო პროექტი — ტესტირების ავტომატიზაცია

სატესტო ვებსაიტი: https://automationexercise.com

## გუნდის წევრები

- **ნინი სიხუაშვილი** — ავთენტიფიკაცია (4 UI + 3 API)
- **ნუცა ჯაშიაშვილი** — პროდუქტები და ძიება (3 UI + 4 API)
- **ანი თევდორაშვილი** — კალათა, შეკვეთა, ანგარიშის მართვა (3 UI + 3 API)

სულ: 20 ტესტი (10 UI + 10 API)

## ტექნოლოგიური სტეკი

- Java 17
- Selenium WebDriver 4
- TestNG
- RestAssured
- Maven
- Allure Reports

## ტესტ-ქეისები

### UI ტესტები (10)

| # | ტესტ-ქეისი | პასუხისმგებელი |
|---|-----------|---------------|
| TC1 | Register User | ნინი |
| TC2 | Login User (სწორი მონაცემები) | ნინი |
| TC3 | Login User (არასწორი მონაცემები) | ნინი |
| TC4 | Logout User | ნინი |
| TC8 | Verify All Products + detail page | ნუცა |
| TC9 | Search Product | ნუცა |
| TC21 | Add review on product | ნუცა |
| TC12 | Add Products in Cart | ანი |
| TC14 | Place Order: Register while Checkout | ანი |
| TC17 | Remove Products From Cart | ანი |

### API ტესტები (10)

| # | ტესტ-ქეისი | პასუხისმგებელი |
|---|-----------|---------------|
| API 1 | Get All Products List | ნუცა |
| API 3 | Get All Brands List | ნუცა |
| API 5 | POST To Search Product | ნუცა |
| API 6 | Search Product without parameter | ნუცა |
| API 7 | Verify Login (Valid) | ნინი |
| API 10 | Verify Login (Invalid) | ნინი |
| API 11 | Create/Register User Account | ნინი |
| API 12 | DELETE User Account | ანი |
| API 13 | PUT Update User Account | ანი |
| API 14 | GET User Detail By Email | ანი |

## ტესტების გაშვება

საჭიროა Java 17+, Maven და Chrome ბრაუზერი.

ყველა ტესტის გაშვება:
```
mvn clean test
```

მხოლოდ UI ტესტები:
```
mvn clean test -Dtest="ge.finalproject.ui.*"
```

მხოლოდ API ტესტები:
```
mvn clean test -Dtest="ge.finalproject.api.*"
```

## Allure რეპორტის გენერაცია

```
mvn allure:serve
```

## პროექტის სტრუქტურა

პროექტი აგებულია Page Object Model (POM) პატერნით. თითოეულ გვერდს აქვს საკუთარი კლასი ლოკატორებით და მეთოდებით. ტესტები დაყოფილია UI და API პაკეტებად. DriverManager იყენებს ThreadLocal-ს პარალელური გაშვებისთვის. გამოყენებულია მხოლოდ explicit wait-ები.
