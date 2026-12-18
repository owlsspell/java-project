package main;

class Employee {
    private String name;
    private String department;
    private int age;
    private double salary;

    public Employee(String name, String department, int age, double salary){
        this.name = name;
        this.department = department;
        this.age = age;
        this.salary = salary;
    }

    public String getDepartment(){
        return this.department;
    }
    public double getSalary(){
        return this.salary;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
}
