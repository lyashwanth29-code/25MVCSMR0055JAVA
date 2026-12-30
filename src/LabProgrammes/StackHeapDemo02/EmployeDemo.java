package LabProgrammes.StackHeapDemo02;

class Employee{
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display(){
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + salary);
        System.out.println("-----------------");
    }
}

public class EmployeDemo {
    public static void main(String[] args) {
        Employee obj1 = new Employee(70, "Niklesh", 202000);
        Employee obj2 = new Employee(43, "Nandhu", 100000);
        Employee obj3 = new Employee(33, "Tharak", 10000);
        obj1.display();
        obj2.display();
        obj3.display();
    }
}