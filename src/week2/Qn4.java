package week2;

interface CanFly {
    void fly();
}

class Bird implements CanFly {
    public void fly() {
        System.out.println("Bird flys");
    }
}

class WildAnimal {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Eagle extends WildAnimal implements CanFly {
    public void fly() {
        System.out.println("Eagle soars high.");
    }
}

public class Qn4 {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}