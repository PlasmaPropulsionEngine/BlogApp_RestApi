# 🧪 Selenium Automation Framework – BlogApp REST API

## 📌 Project Overview

This project is an automated UI testing framework built using **Selenium WebDriver with Java** to test the Blog Application developed using Spring Boot.

The framework automates end-to-end user workflows such as login, blog creation, and validation of UI behavior integrated with backend APIs.

It follows a scalable and maintainable architecture using the **Page Object Model (POM)** design pattern.

---

## 🚀 Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Build Tool:** Maven
* **Testing Framework:** TestNG
* **Backend:** Spring Boot (Blog REST API)
* **Design Pattern:** Page Object Model (POM)
* **Version Control:** Git

---

## 📂 Project Structure

```
BlogApp_RestApi/
│── src/
│   ├── main/java
│   │   ├── pages/              # Page classes (POM)
│   │   ├── utils/              # Driver setup, utilities
│   │
│   ├── test/java
│   │   ├── testcases/          # Test classes
│
│── src/test/resources
│   ├── config.properties       # Configuration
│   ├── testdata/               # Test data
│
│── screenshots/                # Failure screenshots
│── reports/                    # Test reports
│── pom.xml                     # Dependencies
```

---

## ⚙️ Features

* ✅ End-to-End UI Automation
* ✅ Page Object Model (POM) Implementation
* ✅ Reusable Selenium utilities
* ✅ Configurable browser execution
* ✅ Screenshot capture on failure
* ✅ Clean and modular framework

---

## 🛠️ Setup Instructions

### 1️⃣ Clone Repository

```
git clone https://github.com/PlasmaPropulsionEngine/BlogApp_RestApi.git
cd BlogApp_RestApi
git checkout seleniumscript
```

---

### 2️⃣ Install Dependencies

```
mvn clean install
```

---

### 3️⃣ Configure Environment

Update `config.properties`:

```
baseUrl=http://localhost:8080
browser=chrome
```

---

## ▶️ Running Tests

### Run all tests

```
mvn test
```

### Run specific test

```
mvn -Dtest=TestClassName test
```

---

## 🧪 Test Scenarios Covered

* User Registration & Login
* Blog Creation
* Blog Update & Delete
* Category Selection
* UI Validation
* End-to-End Flow Testing

---

## 📸 Screenshots

Screenshots for failed test cases are stored in:

```
/screenshots
```

---

## 📊 Reporting

Reports are generated after execution:

```
/reports
```

---

## 🧩 Design Pattern

### Page Object Model (POM)

* Separates UI locators from test logic
* Improves maintainability
* Enhances code reusability

---

## 🧪 Sample Test Case

```java
@Test
public void verifyLogin() {
    LoginPage login = new LoginPage(driver);
    login.enterUsername("user");
    login.enterPassword("password");
    login.clickLogin();

    Assert.assertTrue(homePage.isLoginSuccessful());
}
```

---

## ⚠️ Prerequisites

* Java 8+
* Maven installed
* Chrome / Firefox browser
* ChromeDriver / WebDriverManager

---

## 🔮 Future Enhancements

* CI/CD integration (Jenkins / GitHub Actions)
* Parallel execution
* Docker support
* Cloud execution (BrowserStack / Sauce Labs)

---

## 👤 Author

**Karan Salve**

* Java Developer | Automation Tester
* Skills: Selenium, Spring Boot, REST Assured

---

## 📄 License

This project is for learning and automation practice purposes.
