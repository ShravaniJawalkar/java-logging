package org.example.model;

import java.util.Optional;

public class Employee {
    private final String name;
    private final int age;
    private final String department;
    private final double salary;
    private final Optional<String> manager; // Empty if no manager

    public Employee(String name, int age, String department, double salary, String manager) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
        this.manager = Optional.ofNullable(manager);
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getDepartment() {
        return department;
    }
    public double getSalary() {
        return salary;
    }
    public Optional<String> getManager() {
        return manager;
    }
}