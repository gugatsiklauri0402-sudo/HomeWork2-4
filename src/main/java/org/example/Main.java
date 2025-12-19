package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 public class Main {
    public static void main(String[] args) {

        AutomationEngineer engineer1 = new AutomationEngineer();
        engineer1.name = "გუგა";
        engineer1.experience = 2;
        engineer1.setSalary(5000);

        engineer1.work();
        engineer1.showPosition();
        engineer1.calculateSalary();



    }
 }