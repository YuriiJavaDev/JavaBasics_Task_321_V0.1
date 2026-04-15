# Pet Simulator: Fulfilling Abstract Contracts (JavaBasics_Task_321_V0.1)

## 📖 Description
In software design, an **Abstract Class** acts as a blueprint that cannot be instantiated on its own. It defines what a group of objects should do, but not necessarily how they do it. This project demonstrates the transition from an abstract concept to a concrete implementation. The `Animal` class defines a mandatory `makeSound()` contract, which the `Dog` class must implement. This ensures that every specific animal added to the simulator will have its own "voice," maintaining architectural integrity through enforced polymorphism.

## 📋 Requirements Compliance
- **Contract Definition**: Established an abstract `Animal` class with a mandatory `makeSound()` method.
- **Contract Fulfillment**: Implemented the `Dog` class, providing a concrete realization of the abstract method.
- **Polymorphic Reference**: Used an `Animal` type variable to hold a `Dog` instance, demonstrating upcasting.
- **Runtime Execution**: Verified that the specific "Woof-woof!" output is triggered correctly.

## 🚀 Architectural Stack
- Java 8+ (Abstract Classes, Abstract Methods, Polymorphism)

## 🏗️ Implementation Details
- **Animal**: The abstract authority defining the "sound" rule.
- **Dog**: The concrete class that provides the specific barking behavior.
- **PetSimulatorLauncherApp**: The entry point for testing the pet's voice.

## 📋 Expected result
```text
Woof-woof!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_321/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── PetSimulatorLauncherApp.java
    │                 └── pet/
    │                     ├── dog/
    │                     │   └── Dog.java
    │                     └── Animal.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.pet.Animal;
import com.yurii.pavlenko.pet.dog.Dog;

public class PetSimulatorLauncherApp {

    public static void main(String[] args) {

        Animal pet = new Dog();

        pet.makeSound();
    }
}
```
```java
package com.yurii.pavlenko.pet;

public abstract class Animal {

    public abstract void makeSound();
}
```
```java
package com.yurii.pavlenko.pet.dog;

import com.yurii.pavlenko.pet.Animal;

public class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Woof-woof!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
