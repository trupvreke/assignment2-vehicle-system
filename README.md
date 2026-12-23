# Vehicle Management System

**Java Object-Oriented Programming — Assignment 2**

## A. Project Overview

The Vehicle Management System is a Java application developed to demonstrate the main principles of Object-Oriented Programming (OOP).

The project manages different types of vehicles, including cars, motorcycles, and trucks. It demonstrates inheritance, abstraction, encapsulation, polymorphism, and object associations.

The main purpose of this project is to create a class hierarchy and demonstrate how different vehicle objects can be managed using a common superclass.

## B. Class Hierarchy

### 1. Vehicle (Abstract Class)

`Vehicle` is the abstract superclass of the project.

It contains:
- `brand` — vehicle brand.
- `year` — year of manufacture.
- `driver` — assigned driver.

Methods:
- `startEngine()` — abstract method.
- `stopEngine()` — abstract method.
- `displayInfo()` — displays vehicle information.
- `assignDriver()` — assigns a driver.
- `displayDriverInfo()` — displays driver information.

The fields `brand` and `year` use the `protected` access modifier so subclasses can access them.

### 2. Car

`Car` extends the `Vehicle` class.

Additional fields:
- `doors` — number of doors.
- `fuelType` — type of fuel.

It overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.

### 3. Motorcycle

`Motorcycle` extends the `Vehicle` class.

Additional field:
- `hasSidecar` — indicates whether the motorcycle has a sidecar.

It overrides the engine methods and `displayInfo()`.

### 4. Truck

`Truck` extends the `Vehicle` class.

Additional fields:
- `capacity` — loading capacity in tons.
- `numAxles` — number of axles.

It overrides the engine methods and `displayInfo()`.

### 5. Driver

`Driver` represents a vehicle driver.

Fields:
- `name` — driver's name.
- `licenseNumber` — driver's license number.

Method:
- `displayDriverInfo()` — displays driver information.

## C. Object-Oriented Programming Concepts

### Inheritance

Inheritance is implemented using the `extends` keyword. The `Car`, `Motorcycle`, and `Truck` classes inherit common fields and methods from `Vehicle`.

### Abstraction

The `Vehicle` class is abstract and cannot be instantiated directly. It defines abstract methods that must be implemented by its subclasses.

### Encapsulation

Private fields are used to restrict direct access to data. For example, the fields in `Driver` are private.

### Polymorphism

A `Vehicle[]` array stores objects of different subclasses. A loop processes each object using the common `Vehicle` reference.

Overridden methods execute according to the actual object type.

### Method Overriding

Each subclass provides its own implementation of `startEngine()` and `stopEngine()`. The subclasses also override `displayInfo()` to show additional information.

### Constructor Chaining

The `super(brand, year)` statement calls the superclass constructor and initializes inherited fields.

### Aggregation

Driver objects are created independently and assigned to vehicles. The same driver object can be associated with multiple vehicles.

For example, driver Alex Smith is assigned to both the Toyota car and the Volvo truck.

**Note:** The current implementation demonstrates aggregation. Composition is a separate relationship and is not yet implemented in this version.

### Access Modifiers

- `private` restricts access to members within their own class.
- `protected` allows subclasses to access inherited fields.
- Default access allows access within the same package. It was considered when designing the classes, although explicit access modifiers were used for the main fields and methods.

## D. Instructions to Compile and Run

### Requirements
- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE

### Using the terminal

1. Open the project directory.
2. Navigate to the `src` folder.
3. Compile the Java files:

```bash
cd src
javac *.java
```

4. Run the program:

```bash
java Main
```

## E. Screenshots

The following screenshots demonstrate the program output for each vehicle type.

### Car
![Car Output](docs/screenshots/car.png)

### Motorcycle
![Motorcycle Output](docs/screenshots/motorcycle.png)

### Truck
![Truck Output](docs/screenshots/truck.png)

## F. Reflection

During this assignment, I learned how inheritance can simplify program design by allowing multiple subclasses to reuse common fields and methods from a superclass. Instead of writing the same code separately for cars, motorcycles, and trucks, I created an abstract `Vehicle` class. This made the program more organized and easier to maintain.

I also learned how method overriding and polymorphism allow different vehicle types to perform the same operations in their own way. One challenge was understanding access modifiers, especially the difference between `private` and `protected`. I also learned how constructor chaining works through the `super()` keyword and how driver objects can be associated with multiple vehicles using aggregation.

---

**Project:** Vehicle Management System  
**Language:** Java  
**Assignment:** Object-Oriented Programming — Assignment 2