# OOP Concepts Projects

This workspace contains several Java sample applications and exercise projects focused on object-oriented programming (OOP) concepts, Java packages, interfaces, encapsulation, and basic application design patterns.

## Project Structure

- `Main.java`
  - A root-level demo of a functional interface (`UserAction`) and lambda usage.
  - Shows a simple notification engine that iterates over users and executes actions for each.

- `BusTransitStation/`
  - Contains a transit station example project.
  - Demonstrates class organization and likely core Java OOP principles in a separate package.

- `collectionFrameworks/`
  - Contains code examples related to Java collection usage.
  - Includes a `Product.java` model and a `Main.java` application that likely uses lists, maps, or other collections.

- `oopsProjects/`
  - `Discount.java` and `Ecommerce.java` demonstrate pricing and discount strategies using interfaces.
  - Shows input validation, immutability with `final` fields, and business logic separation.
  - `notesTakeaway.md` includes reminders about encapsulation, immutability, and data integrity.

- `SmartHomeApp/`
  - Contains `SmartHomeApp.java` and `NotificationChannel.java`.
  - Demonstrates interface-based alert channels, device modeling, and an automation engine for safety checks.

- `high_capacity_report.txt`
  - A standalone report file included in the workspace.

## Key Concepts Covered

- Java packages and directory structure
- Interfaces and implementation classes
- Lambda expressions and functional interfaces
- Encapsulation with `private` fields
- Immutable state using `final`
- Constructor validation and defensive programming
- Basic application flow and separation of concerns

## How to Compile and Run

From the workspace root, use the Java compiler and runtime.

### Compile a single file

```bash
javac Main.java
javac SmartHomeApp\SmartHomeApp.java
javac oopsProjects\Ecommerce.java
```

### Run the compiled class

```bash
java Main
java SmartHomeApp.SmartHomeApp
java oopsProjects.Ecommerce
```

### Compile and run by package

```bash
cd "k:\Java Full Stack\oopsConceptsProjects"
javac SmartHomeApp\*.java
java SmartHomeApp.SmartHomeApp
```

If you want to compile all Java files in the workspace at once:

```bash
javac **\*.java
```

> Note: On Windows PowerShell, use `Get-ChildItem -Recurse -Filter *.java | ForEach-Object { javac $_.FullName }` if your shell does not support `**` expansion.

## Example Highlights

- `oopsProjects/Ecommerce.java`
  - Implements a `Product` class with validated pricing.
  - Uses `PercentDiscount` and `FlatRateDiscount` strategy implementations.
  - Calculates final prices and prints discount results.

- `SmartHomeApp/SmartHomeApp.java`
  - Creates smart devices with battery-level validation.
  - Uses `EmailAlert` and `SmsAlert` implementations of `NotificationChannel`.
  - Runs a safety check engine that triggers alerts when battery levels are low.

- `Main.java`
  - Demonstrates a clean functional approach to executing actions on user objects.

## Notes

This workspace is ideal for learning and experimenting with Java OOP fundamentals, particularly interface design, constructor validation, and basic package structure. Feel free to extend the examples with additional devices, discount rules, or collection-based data processing.
