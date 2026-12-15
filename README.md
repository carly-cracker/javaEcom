# E-Commerce Product and Order Management System

A console-based Java application that manages a product catalogue, customer shopping carts, discounts, delivery options, payments and receipts. It supports three product categories (physical, digital and subscription), each with its own pricing and delivery rules.


## Features

- Register customers (name and email validation, duplicate emails rejected)
- Add physical, digital and subscription products to the catalogue
- Display product details and category-specific prices
- Shopping carts with stock checks and automatic merging of repeated items
- Order totals with automatic discounts
- Payment by M-Pesa, card or cash on delivery
- Delivery by standard courier, express courier, store pickup or email
- Order summaries and receipts, including failed-payment handling and retry

## Pricing rules

| Category | Unit price | Stock | Delivery |
|---|---|---|---|
| Physical | base price + 16% VAT | tracked, reduced after payment | needs shipping, cost by weight |
| Digital | base price + 5% digital levy | unlimited | email / download link |
| Subscription | monthly fee x months, 7% off from 6 months, 15% off from 12 months | unlimited | email / instant |

**Order total = subtotal - discounts + delivery cost**

Discounts: loyalty members get 3% off, and orders of KES 50,000 or more get 5% off.
Delivery: Standard = KES 300 + 50 per kg, Express = KES 800 + 120 per kg, Store Pickup and Email = free. Orders with only digital or subscription items automatically use email delivery.

## Requirements

- JDK 17 or newer (check with `javac -version`)
- No external libraries

## Project structure

All source files are in one folder, in the default package.

```
.
├── Product.java               abstract parent of all products
├── PhysicalProduct.java
├── DigitalProduct.java
├── SubscriptionProduct.java
├── Customer.java              owns a ShoppingCart
├── ShoppingCart.java
├── CartItem.java
├── Order.java                 totals, discounts and payment status
├── Receipt.java               formats receipts
├── PaymentMethod.java         interface
├── AbstractPayment.java
├── MpesaPayment.java
├── CardPayment.java
├── CashOnDelivery.java
├── PaymentResult.java
├── DeliveryMethod.java        interface
├── WeightBasedDelivery.java   abstract: base fee + per-kg fee
├── StandardDelivery.java
├── ExpressDelivery.java
├── StorePickup.java
├── EmailDelivery.java
├── DiscountPolicy.java        interface
├── LoyaltyDiscount.java
├── BulkOrderDiscount.java
├── OutOfStockException.java
├── Store.java                 facade: the main entry point
├── Sprint2Demo.java           catalogue demo
├── Sprint3Demo.java           cart, delivery and discount demo
├── Sprint4Demo.java           full order flow with receipts
├── ConcurrencyDemo.java 
└── TestRunner.java            test suite
```

## Build and run

From inside the project folder:

```
javac *.java
java Main     # full demonstration with receipts
java TestRunner      # run the tests
```

The earlier demos can be run the same way (`java Sprint2Demo`, `java Sprint3Demo`).

## What the demo shows

`Main` registers two customers, adds six products and processes four orders:

1. A mixed physical, digital and subscription order paid by **M-Pesa** with express delivery
2. A digital-only order paid by **card** (delivery switches to email automatically)
3. A payment that fails because of an invalid M-Pesa number (the cart is kept)
4. A successful retry using **cash on delivery**

## Tests

`TestRunner` runs 33 checks without needing JUnit and prints `Result: 33 passed, 0 failed` when everything works. The tests are grouped by inheritance, polymorphism, interfaces, discounts, composition and order flow, and validation.

## Design overview

| Concept | Where it is used |
|---|---|
| **Inheritance** | `Product` and its three subclasses; `WeightBasedDelivery` and its subclasses; `AbstractPayment` and its subclasses |
| **Polymorphism** | `getUnitPrice()`, `getDetails()`, `pay()`, `calculateCost()` and `calculate()` behave differently depending on the real object |
| **Interfaces** | `PaymentMethod`, `DeliveryMethod`, `DiscountPolicy` |
| **Composition** | `Customer` has a `ShoppingCart`, which has `CartItem`s; `Order` holds its items, delivery, discounts and payment result |
| **Design principles** | SOLID, Strategy pattern (payment, delivery, discounts), Facade pattern (`Store`), encapsulation |

Adding a new product type, payment method, delivery option or discount rule means writing one new class. Existing code does not need to change.

## Extending the system

- **New payment method:** create a class that extends `AbstractPayment` and implements `pay(double)`.
- **New delivery option:** implement `DeliveryMethod`, or extend `WeightBasedDelivery` if it is priced by weight.
- **New discount:** implement `DiscountPolicy` and register it with `store.addDiscountPolicy(...)`.
- **New product category:** extend `Product` and implement `getUnitPrice()`, `getCategory()` and `requiresShipping()`.

## Known limitations

- Money is stored as `double`; a production system should use `BigDecimal`.
- Data is kept in memory only (no database).
- Not thread-safe: simultaneous checkouts of the last item could oversell stock.
- Cash on delivery is recorded as paid at checkout rather than pending.
- Console interface only.

## Documentation

The UML class diagram and the technical report are submitted separately with this project.