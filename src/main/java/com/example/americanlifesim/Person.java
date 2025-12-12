package com.example.americanlifesim;

public class Person {
    private int wealth;
    private int happiness;
    private int family;
    private int age;
    private int salary;
    private boolean marriage;

    public Person(int wealth, int happiness, int family, int age) {
        this.wealth = wealth;
        this.happiness = happiness;
        this.family = family;
        this.age = age;
    }


    public int getWealth() {
        return wealth;
    }

    public void setWealth(int wealth) {
        this.wealth = wealth;
    }

    public int getHappiness() {
        return happiness;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public int getFamily() {
        return family;
    }

    public void setFamily(int family) {
        this.family = family;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public boolean isMarriage() {
        return marriage;
    }

    public void setMarriage(boolean marriage) {
        this.marriage = marriage;
    }
}
