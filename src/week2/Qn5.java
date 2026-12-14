package week2;

public class Qn5 {

    static class Animal {
        Animal() {
            System.out.println("Animal created");
        }
    }

    static class Dog extends Animal {
        Dog() {
            super(); // Explicitly calls the parent Animal constructor
            System.out.println("Dog created");
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
    }
}