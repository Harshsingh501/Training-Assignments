import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;

public class StreamAssignment3 {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "IT", 60000, "john@mail.com",
                        Arrays.asList("Java", "Spring")),
                new Employee(2, "Alice", "HR", 50000, "alice@mail.com",
                        Arrays.asList("Communication")),
                new Employee(3, "Bob", "IT", 70000, "bob@mail.com",
                        Arrays.asList("Java", "Microservices")),
                new Employee(4, "David", "Finance", 65000, "david@mail.com",
                        Arrays.asList("Excel", "Accounting"))
        );
          System.out.println("Assignment 1");
        List<String> name = Arrays.asList("John", "Alice", "Bob", "David");

        String result = name.stream()
                .collect(Collectors.joining(","));

        System.out.println(result);

        System.out.println("Assignment 2");
        Map<Integer, String> employeeMap = employees.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Employee::getName
                ));

        System.out.println(employeeMap);


        System.out.println("Assignment 3");
        Map<String, List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        groupedByDept.forEach((dept, empList) -> {
            System.out.println(dept + " -> " + empList.size() + " employees");
        });
        //Assinment 4
        System.out.println(" Assignment  4");
        Map<String, Long> employeeCountByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                ));

        System.out.println(employeeCountByDept);

        System.out.println("Assignment 5");
        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        System.out.println(avgSalaryByDept);

               System.out.println("Assignment 6");
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

                Map<Boolean, List<Integer>> partitionedNumbers = numbers.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

                System.out.println("Even Numbers: " + partitionedNumbers.get(true));
                System.out.println("Odd Numbers: " + partitionedNumbers.get(false));


                System.out.println("Assignment 7");

        Map<Boolean, List<Employee>> partitionedEmployees = employees.stream()
                .collect(Collectors.partitioningBy(emp -> emp.getSalary() > 50000));

        System.out.println("Salary > 50k:");
        partitionedEmployees.get(true)
                .forEach(emp -> System.out.println(emp.getName()));

        System.out.println("\nSalary ≤ 50k:");
        partitionedEmployees.get(false)
                .forEach(emp -> System.out.println(emp.getName()));
        System.out.println("Assignment 8");

        Map<String, Optional<Employee>> highestSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                ));

        highestSalaryByDept.forEach((dept, emp) ->
                System.out.println(dept + " -> " +
                        emp.get().getName() + " : " +
                        emp.get().getSalary())
        );
        System.out.println("Assignment 9");

        Map<String, List<String>> namesByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));

        namesByDept.forEach((dept, names) ->
                System.out.println(dept + " -> " + names)
        );
        System.out.println("Assignment 10");

        Map<String, List<String>> deptToEmployeeNames = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));

        System.out.println(deptToEmployeeNames);

    }
}


