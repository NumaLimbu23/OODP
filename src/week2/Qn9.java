package week2;

public class Qn9 {

    interface Runnable {
        void run();
    }

    static class Car implements Runnable {
        public void run() {
            System.out.println("Car is running.");
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.run();
    }
}