package model;

public class Employee {

    private int empId;
    private String name;
    private String department;
    private int capacity;
    private double performanceRating;

    public Employee() {}

    public Employee(String name, String department, int capacity, double performanceRating) {
        this.name = name;
        this.department = department;
        this.capacity = capacity;
        this.performanceRating = performanceRating;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getPerformanceRating() {
        return performanceRating;
    }

    public void setPerformanceRating(double performanceRating) {
        this.performanceRating = performanceRating;
    }
}