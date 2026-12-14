package week2;

public class Qn12 {

    interface A {
        default void show() {
            System.out.println("Default show() from Interface A");
        }
    }

    interface B {
        default void show() {
            System.out.println("Default show() from Interface B");
        }
    }

    static class C implements A, B {
            public void show() {
            A.super.show();
            B.super.show();
        }
    }

    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}