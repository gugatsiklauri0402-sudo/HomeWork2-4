package org.example;

public class AutomationEngineer extends Employee {
    public String name;
    int experience;
    private int salary;

    void showPosition() {
        System.out.println("პოზიცია: ავტომატიზაციის ინჟინერი");
    }


    void calculateSalary() {
        System.out.println("ხელფასი : " + 5000);
    }


    public void setSalary(int salary) {
        this.salary = salary;
    }
}