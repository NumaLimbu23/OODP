package week2;

public class Qn10 {

    interface Swimable {
        void swim();
    }

    interface Flyable {
        void fly();
    }

    static class Duck implements Swimable, Flyable {
        public void swim() {
            System.out.println("Duck is swimming.");
        }

        public void fly() {
            System.out.println("Duck is flying.");
        }
    }

    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.swim();
        duck.fly();
    }
}