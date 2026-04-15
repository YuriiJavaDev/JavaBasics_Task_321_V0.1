package com.yurii.pavlenko.app;

import com.yurii.pavlenko.pet.Animal;
import com.yurii.pavlenko.pet.dog.Dog;

/**
 * Entry point for demonstrating abstract-to-concrete implementation.
 */
public class PetSimulatorLauncherApp {

    public static void main(String[] args) {
        // Polymorphism: we treat the Dog as a general Animal
        Animal pet = new Dog();

        // The specific implementation in Dog is called
        pet.makeSound();
    }
}