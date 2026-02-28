# Amazon Automation Project (Selenium - Java)

## 📌 Project Overview

This project automates an end-to-end shopping scenario on **Amazon Egypt (https://www.amazon.eg/)** using **Selenium with Java**.

The automation simulates a real user purchasing video games with specific filters, validations, and checkout verification.

---

## ✅ Automated Scenario

The script performs the following steps:

1. Open Amazon.eg and log in  
2. Open the **"All"** menu from the left side  
3. Navigate to **Video Games → All Video Games**  
4. Apply filters:
   - Free Shipping  
   - State: New  
5. Sort products by **Price: High to Low**  
6. Add all products priced below **15,000 EGP** to the cart  
   - If no product matches, navigate to the next page  
7. Assert that the added products exist in the cart page  
8. Add a new shipping address  
9. Select **Cash on Delivery** as the payment method  
   - Select payment by VALU if the COD option is not available  
10. Validate that the total amount is correct (including shipping fees if exists)

---

## 🛠️ Technologies Used

- Java 19  
- Selenium WebDriver 4  
- JUnit 4  
- ChromeDriver  
- IntelliJ IDEA  
- Page Object Model (POM) Design Pattern  

---

## 🚀 How To Run The Project

1. Clone the repository  
2. Open the project in **IntelliJ IDEA**  
3. Make sure Google Chrome is installed  
4. Run the main class  

Entry Point: `AmazonClass.java`

---

## 📂 Project Structure
src/

├── Driver/

│   └── DriverClass.java

├── WebPages/

│   ├── EmailOrPhonePage.java

│   ├── PasswordPage.java

│   ├── HomePage.java

│   ├── MenuPage.java

│   ├── VideoGamesPage.java

│   ├── ShoppingCartPage.java

│   └── PaymentProcess.java

└── automationTask/

    └── AmazonClass.java
