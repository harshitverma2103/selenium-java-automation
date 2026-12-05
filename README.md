# Selenium Java Automation

A collection of Java examples for practicing browser automation with Selenium WebDriver. The examples use Chrome to navigate pages, interact with form controls, and check results on public practice sites.

## Prerequisites

- JDK 25 or newer with support for `--release 25`
- Apache Maven
- Google Chrome
- Internet access to download Maven dependencies and reach the practice sites

## Build and run

From the repository root, compile the examples with Maven.

```sh
mvn compile
```

Import the repository as a Maven project in your IDE and run the `main` method in [`HomePageDetails`](src/main/java/selenium/HomePageDetails.java). Chrome opens the Automation Exercise home page, prints its title and URL to the console, and closes.

Each example has its own `main` method. `StaticDropdown` and `LoginRedirectCheck` use TestNG assertions to check their results during execution.

## Examples

| Class | What it does |
| --- | --- |
| [`HomePageDetails`](src/main/java/selenium/HomePageDetails.java) | Prints the Automation Exercise home page title and URL. |
| [`BrowserBackNavigation`](src/main/java/selenium/BrowserBackNavigation.java) | Opens Google, navigates to the Automation Exercise login page, and goes back. |
| [`LoginRedirectCheck`](src/main/java/selenium/LoginRedirectCheck.java) | Submits the login form and checks that it redirects to the home page. The example requires a valid Automation Exercise practice account. |
| [`StaticDropdown`](src/main/java/selenium/StaticDropdown.java) | Selects USD from a currency dropdown and verifies the selection. |
| [`StaticDropdown2`](src/main/java/selenium/StaticDropdown2.java) | Increases the adult passenger count in a custom dropdown. |
| [`DynamicDropdown`](src/main/java/selenium/DynamicDropdown.java) | Selects Bengaluru (`BLR`) and Chennai (`MAA`) in the flight dropdowns. |
| [`AutoSuggestionDropdown`](src/main/java/selenium/AutoSuggestionDropdown.java) | Enters `ind` and selects India from the autocomplete suggestions. |
| [`handleCheckbox`](src/main/java/selenium/handleCheckbox.java) | Selects the Friends and Family checkbox, then prints its selection state and the total number of checkboxes on the page. |
