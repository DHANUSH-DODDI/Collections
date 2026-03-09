package FunctionalProgramming;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Employee{
    String name;
    int salary;
    Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }
    public String toString(){
        return name + " " + salary;
    }
}

public class FunctionalInterfacesDemo {
    public static void main(String[] args) {
        List<Employee> employees = List.of(

                new Employee("Dhanush",98478),
                new Employee("rohit",34448),
                new Employee("sachin",45478)

        );

        Predicate<Employee> highestSalary = e->e.salary>5000;

        Function<Employee,Employee> increaseSalary = e->new Employee(e.name,(int)(e.salary * 1.1));

        Consumer<Employee> printer = System.out::println;

        employees.stream()
                .filter(highestSalary)          // Predicate
                .map(increaseSalary)         // Function
                .forEach(printer);
    }

}
