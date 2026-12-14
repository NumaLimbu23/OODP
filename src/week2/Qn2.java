package week2;

public class Qn2 {

    static class Person {
        void displayInfo() {
            System.out.println("Name: Numa Limbu");
        }
    }

    static class Employee extends Person {
        void displayRole() {
            System.out.println("Role: Speaker");
        }
    }

    static class Manager extends Employee {
        void displayDepartment() {
            System.out.println("Department: OODP");
        }
    }

    public static void main(String[] args) {
        Manager mgr = new Manager();
        mgr.displayInfo();       
        mgr.displayRole();       
        mgr.displayDepartment(); 
    }
}