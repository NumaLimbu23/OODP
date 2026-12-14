package week2;

public class Qn8 {

    abstract static class Appliance {
        void turnOn() {
            System.out.println("Appliance is ON.");
        }

        abstract void operate();
    }

    static class WashingMachine extends Appliance {
        void operate() {
            System.out.println("WashingMachine is washing clothes...");
        }
    }

    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();
        wm.turnOn();  
        wm.operate(); 
    }
}