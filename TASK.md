### You're creating a pet simulator game where each animal must make a unique sound. You already know that all animals make *some* sound, but it's not yet clear which one is specific to each species.

#### - Start by creating an abstract Animal class with an abstract makeSound() method. This will be the general contract: every animal in your game must be able to make a sound.

#### - Now it's time to add the first concrete pet—a faithful dog! Create a Dog class that inherits from your abstract Animal. Since Dog is no longer abstract, it must "fulfill the contract" and implement the makeSound() method. Make Dog implement makeSound() to print a joyful "Woof-woof!" Now your dog can truly "talk"!

```java
// Problem: abstract class Animal and its descendant Dog, which implements makeSound()
public class PetSimulatorLauncherApp {
    public static void main(String[] args) {
        // Demonstrating polymorphism: a base type variable references a subclass object
        Animal pet = new Dog();
        pet.makeSound(); // Expected output: "Woof-woof!"
    }
}
```
