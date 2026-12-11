package JavaLabPlan;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + salary;
    }
}

public class p17 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "Aman", 45000));
        employees.add(new Employee(2, "Riya", 65000));
        employees.add(new Employee(3, "Karan", 35000));
        employees.add(new Employee(4, "Neha", 75000));

        employees.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee first, Employee second) {
                return Double.compare(first.salary, second.salary);
            }
        });

        System.out.println("Sorted using an anonymous Comparator:");
        employees.forEach(System.out::println);

        employees.sort((first, second) ->
                Double.compare(second.salary, first.salary));

        System.out.println("\nSorted using a lambda expression:");
        employees.forEach(System.out::println);

        Predicate<Employee> goodSalary = employee -> employee.salary > 50000;
        Function<Employee, String> getName = employee -> employee.name;
        Consumer<Employee> showEmployee = employee -> System.out.println(employee);
        Supplier<Employee> createEmployee =
                () -> new Employee(5, "Kabir", 55000);

        System.out.println("\nEmployees earning more than 50000:");
        employees.stream().filter(goodSalary).forEach(showEmployee);

        System.out.println("\nEmployee names:");
        employees.stream().map(getName).forEach(System.out::println);

        System.out.println("\nA new employee:");
        System.out.println(createEmployee.get());
    }
}
