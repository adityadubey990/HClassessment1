import java.util.*;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;



public class Employeemanagement {
    public static class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    void displayname(){
        System.out.println("Name: " + name);
    }
}

    public static void main(String[] args) {
        
        List<Employee> employees = Arrays.asList(
            new Employee("Om", 45000),
            new Employee("Shivam", 35000),
            new Employee("Omik", 55000),
            new Employee("Saransh", 40000)
        );

        Predicate<Employee> higherSalary = e -> e.salary > 40000;

        for(Employee e : employees){
            if(higherSalary.test(e)){
                System.out.println("Higher salary then 40000:" + e.name);


            }

        }

        Function<Employee, String> toUppercase = e-> e.name.toUpperCase();

        for(Employee e : employees){
        System.out.println("Uppercase name: " + toUppercase.apply(e));
        }

        Consumer<Employee> display = e-> {
            
            System.out.println("Name: " + e.name);
            System.out.println("Salary: " + e.salary);
        };
        for(Employee e : employees){
            display.accept(e);
        }
        
        Supplier<String> defaultEmployee = () -> "defaultEmployee";
        System.out.println("Default employee: " + defaultEmployee.get());

    Consumer<Employee> displayName = Employee::displayname;
    for(Employee e : employees){
        displayName.accept(e);
    }

        

    }
}
    

