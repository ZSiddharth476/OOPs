class Employee extends Person {

    int employeeID;
    double salary;

    // Employee constructor
    Employee(String name, int age, int employeeID, double salary) {

        // Calling Person constructor
        super(name, age);

        this.employeeID = employeeID;
        this.salary = salary;
    }

    // Display employee details
    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(
                "Kartik",
                20,
                101,
                50000
        );

        e1.display();
    }
}