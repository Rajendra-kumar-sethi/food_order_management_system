# **🍔 Food Order Management System** #

A backend-based Food Ordering System built using Spring Boot that simulates real-world applications like Zomato/Swiggy. It allows customers to place orders, manage items, and handle payments with proper business logic and data consistency.

---

## 🚀 Features

* 👤 Customer Management (Create, Update, Delete, Fetch)
* 🍽️ Restaurant & Menu Management
* 🛒 Order Placement with multiple items
* ➕ Add / Update / Remove Order Items
* 💰 Automatic Subtotal & Total Amount Calculation
* 💳 Payment Processing with validation
* 🔄 Order Status Management (Created → Delivered)
* ❌ Order Cancellation with conditions
* 🔍 Search Orders (by status, customer, amount range, restaurant)

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Frameworks:** Spring MVC, Spring Data JPA (Hibernate)
* **Database:** MySQL / PostgreSQL
* **API Testing:** Postman
* **Build Tool:** Maven

---

## 📡 API Endpoints

### 👤 Customer APIs

* POST `/customer` → Create customer
* GET `/customer` → Get all customers
* GET `/customer/{id}` → Get by ID
* PUT `/customer` → Update
* DELETE `/customer/{id}` → Delete

---

### 🍽️ Restaurant APIs

* POST `/restaurant` → Add restaurant
* GET `/restaurant` → Get all
* GET `/restaurant/{id}` → Get by ID
* GET `/restaurant/location?loc=...` → Get by location

---

### 🍔 MenuItem APIs

* POST `/menu` → Add item
* GET `/menu` → Get all items
* GET `/menu/{id}` → Get by ID
* PUT `/menu/{id}` → Update price
* DELETE `/menu/{id}` → Delete item

---

### 📦 Order APIs

* POST `/order` → Place order
* GET `/order` → Get all orders
* GET `/order/{id}` → Get by ID
* GET `/order/customer/{id}` → Orders of customer
* GET `/order/status?status=...` → By status
* GET `/order/amount?min=&max=` → By amount range
* GET `/order/restaurant/{id}` → By restaurant
* PUT `/order/{id}/status?status=...` → Update status
* PUT `/order/{id}/cancel` → Cancel order

---

### 🧾 OrderItem APIs

* POST `/orderitem` → Add item to order
* PUT `/orderitem/{id}?qty=` → Update quantity
* DELETE `/orderitem/{id}` → Remove item
* GET `/orderitem/order/{id}` → Get items of order

---

### 💳 Payment APIs

* POST `/payment` → Add / Update payment
* PUT `/payment/{id}/method?method=` → Update payment method

---

## 🧠 Business Logic Highlights

* ✔ Subtotal = Quantity × Price (auto calculated)
* ✔ Total Amount = Sum of all order items
* ✔ Payment Amount must match Order Total
* ✔ One Order → One Payment only
* ✔ Order must contain at least one item
* ✔ Cannot cancel order after preparation stage

---

## 📌 Project Structure

Controller → Service → DAO → Repository → Entity

---

## 🔥 Author

**Rajendra Kumar sethi**

