PizzaStore
A Java console-based Point of Sale (POS) application for PIZZA-LICIOUS that allows customers to build custom pizzas, order drinks and garlic knots, and generate professional receipts.

Description of the Project
PIZZA-LICIOUS is a pizza ordering application built using Java and Object-Oriented Programming principles. Customers can create fully customized pizzas by selecting a size, crust type, toppings, sauces, and stuffed crust options. The application also allows customers to order drinks and garlic knots. Orders can be reviewed before checkout, and professionally formatted receipts are automatically generated and saved. The application includes bonus Signature Pizzas such as Margherita and Veggie Pizza for quick ordering.

Repository
GitHub Repository:

PizzaStore1

Class Diagram <img width="1137" height="1131" alt="PizzaStore drawio (3)" src="https://github.com/user-attachments/assets/3844c351-0f74-457f-a9f0-1e533ff553f9" />

Class Diagram


Features
Create a new order
Build a custom pizza
Select pizza size (Small, Medium, Large)
Select crust type (Thin, Regular, Thick, Cauliflower)
Add premium meat toppings
Add extra meat portions
Add premium cheese toppings
Add extra cheese portions
Add regular toppings
Add sauces
Add stuffed crust
Add drinks
Add garlic knots
Review complete order before checkout
Generate detailed receipt files
Cancel orders
Bonus: Margherita Signature Pizza
Bonus: Veggie Signature Pizza
User Stories
As a customer, I want to create a new order so that I can purchase food.
As a customer, I want to build my own pizza so that I can customize my meal.
As a customer, I want to choose toppings so that I can create my favorite pizza.
As a customer, I want to add drinks and garlic knots so that I can complete my meal.
As a customer, I want to view my order before checkout so that I can verify it is correct.
As a customer, I want a receipt generated so that I have a record of my purchase.
As a customer, I want signature pizza options so that I can quickly order popular pizzas.
Setup
Prerequisites
Java 17 (Amazon Corretto)
IntelliJ IDEA Community Edition
Git
GitHub Account
Running the Application
Clone the repository:
git clone https://github.com/Mohammad5800/PizzaStore1.git
Open the project in IntelliJ IDEA.

Open:

src/main/java/com/pluralsight/Program.java
Run Program.java.

Follow the menu options displayed in the console.

Data and Configuration
Receipts are automatically saved in the receipts folder.
Each receipt file is named using the current date and time.
Example receipt filename:
20261203-194533.txt
Technologies Used
Java 17
IntelliJ IDEA
Git
GitHub
Maven
Object-Oriented Programming (OOP)
File I/O
Demo <img width="459" height="806" alt="Screenshot 2026-12-04 093643" src="https://github.com/user-attachments/assets/33bb4c39-54e4-4253-9b24-8079f922fb60" />

<img width="1165" height="903" alt="image" src="https://github.com/user-attachments/assets/362d5485-e758-4316-8469-02124253730f" />


Main Menu
Main Menu

Pizza Ordering
Pizza Ordering

A Piece of Code I Am Proud Of
for (Topping topping : toppings) {
price = price.add(topping.getPrice(size));
}
This code dynamically calculates the price of a pizza regardless of how many toppings the customer chooses. It demonstrates polymorphism because each topping type calculates its own cost while the Pizza class handles them through the Topping parent class.

Future Work
Add customer names and phone numbers
Add coupons and discounts
Add delivery ordering
Add online ordering support
Add sales reporting
Create a graphical user interface (GUI)
Resources
Java YearUp Fall 2026 Hub: https://raymaroun.github.io/yearup-java-fall2026/
Oracle Java Documentation: https://docs.oracle.com/en/java/
IntelliJ IDEA Documentation: https://www.jetbrains.com/help/idea/
GitHub Documentation: https://docs.github.com/
Author
Mohammad Tayeb

GitHub Profile: https://github.com/Mohammad5800

Project Repository: https://github.com/Mohammad5800/PizzaStore1

Thanksout this project.
Thank you to my classmates for testing and feedback.
Thank you to the Java Focus Academy for providing the project requirements and learning resources.
