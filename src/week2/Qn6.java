package week2;

public class Qn6 {

    static class Vehicle {
        void start() {
            System.out.println("Vehicle engine is starting...");
        }
    }

    static class Car extends Vehicle {
            void start() {
            super.start(); // Calls the parent Vehicle class's start() method
            System.out.println("Car is ready to drive.");
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.start();
    }
}