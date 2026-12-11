import java.util.*;
class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {

        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class Main1{
    public static void main(String[] args){
        List<Employee> employees =Arrays.asList(
             new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );
        // employees.stream()
        //   .filter(e->e.salary<=50000)
        //   .forEach(System.out::println);

        // employees.stream()
        //   .map(e->e.name.toUpperCase())
        //   .forEach(System.out::println);

        // employees.stream()
        //   .sorted(Comparator.comparingDouble(Employee e)->e.salary.reversed())
        //   .forEach(System.out::println);

        // employees.stream()
        //   .map(e->e.department)
        //   .distinct()
        //   .forEach(System.out::println);
        // employees.stream()
        //   .peek(e->System.out.println("Processing :"+ e.name))
        //   .forEach(System.out::println);

        // employees.stream()
        // .limit(3)
        // .forEach(System.out::println);

        // List<List<Employee>> groups = Arrays.asList(
        //   employees.subList(0, 2),
        //   employees.subList(2, 5)
        // );

        // groups.stream()
        //   .flatMap(x -> x.stream())
        //   .forEach(System.out::println);

        // employees.stream()
        //   .takeWhile(e -> e.salary < 60000)
        //   .forEach(System.out::println);

        employees.stream()
          .dropWhile(e->e.salary<60000)
          .forEach(System.out::println);


        

        






         
    }
}