# DemoWebShop POM Automation

## Prerequisites
- JDK 17+
- Maven
- Chrome/Firefox browser

## How to run
1. Update `src/test/resources/config/config.properties` with `url`, `browser` etc.
2. (Optional) Update tests with valid credentials for login test.
3. Run tests:
   - mvn clean test
   or run specific TestNG suite:
   - mvn -Dtest=tests.LoginTest test

## Notes
- Uses WebDriverManager to manage browser drivers automatically.
- Adjust element locators in page objects if DemoWebShop changes.
