package com.yurii.pavlenko.pet.dog;

import com.yurii.pavlenko.pet.Animal;

/**
 * Concrete class representing a dog.
 * Must implement all abstract methods from the Animal class.
 */
public class Dog extends Animal {

    /**
     * Fulfilling the contract by providing a specific implementation.
     */
    @Override
    public void makeSound() {
        System.out.println("Woof-woof!");
    }
}