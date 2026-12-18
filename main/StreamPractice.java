package main;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPractice {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(
                5, 2, 8, 2, 10, 3, 15, 8, 20, 1
        );

        // Get only the even numbers from the list `numbers`
        List<Integer> filteredNumbers = numbers.stream().filter(x -> x % 2 == 0).toList();
        
        // List<Integer> filteredNumbers = numbers.stream().filter(x -> x > 5).sorted().toList();
        // System.out.println(filteredNumbers);

        // Create a new list where each number is multiplied by 2
        List<Integer> multipliedNumbers = numbers.stream().map(n -> n*2).toList();
        // System.out.println(multipliedNumbers);
        
        // Sort `numbers` in ascending order.
        List<Integer> sortedNumbers = numbers.stream().sorted().toList();
        // System.out.println(sortedNumbers);

        //Get a list of numbers without duplicates
        List<Integer> noDublicatesNumbers = numbers.stream().distinct().toList(); 
        // System.out.println(noDublicatesNumbers);

        // System.out.println(numbers.stream().distinct().filter(x -> x>5).map(x -> x*10).sorted(Comparator.reverseOrder()).toList());


        List<String> names = List.of(
            "Anna", "Bob", "Alexander", "John",
            "Anna", "Kate", "Michael", "Tom"
        );

        // Count how many names the list `names` contains.
        long countNames = names.stream().count();
        // System.out.println(countNames);

        // Convert the Stream of names into a List
        // System.out.println(names.stream().toList());

        // Print each name to the console, each on a new line.
        // names.forEach(name -> System.out.println(name));


        // System.out.println(names.stream().filter(name-> name.length() > 4).map(name -> name.toUpperCase()).toList());
        // System.out.println(names.stream().distinct().count());
        
        List<Integer> prices = List.of(
            100, 250, 50, 300, 150, 250, 75
        );
        
        // Calculate the sum of all numbers in the prices list.
        // System.out.println(prices.stream().reduce((i, acc) -> i+acc));

        // System.out.println(prices.stream().filter(i -> i > 100).reduce((x,y) -> x + y));


        // Products
        List<Product> products = List.of(
            new Product("Laptop", "Electronics", 1200),
            new Product("Mouse", "Electronics", 25),
            new Product("Keyboard", "Electronics", 75),
            new Product("Book", "Education", 30),
            new Product("Java Course", "Education", 150),
            new Product("Phone", "Electronics", 800),
            new Product("Notebook", "Education", 10)
        );

        // System.out.println("Electronics: " + products.stream().filter(p -> "Electronics".equals(p.getCategory())).map(Product::getName).toList());
        // System.out.println("Names: " + products.stream().map(Product::getName).toList());
        // System.out.println("More then 100: " + products.stream().filter(p-> p.getPrice() > 100).sorted(Comparator.comparing(Product::getPrice)).map(Product::getName).toList());
        // System.out.println(products.stream().map(Product::getPrice).reduce(0.0, Double::sum));
        // System.out.println("Education: " + products.stream().filter(p -> "Education".equals(p.getCategory())).sorted(Comparator.comparing(Product::getName)).map(Product::getName).toList());
        // System.out.println("Max price: " + products.stream().max(Comparator.comparing(Product::getPrice)).map(p -> p.getName() + " " + p.getPrice())); 
        // System.out.println(products.stream().sorted(Comparator.comparing(Product::getPrice)).limit(3).map(Product::getName).toList());
    
        //Employees
        List<Employee> employees = List.of(
            new Employee("Anna", "IT", 25, 3000),
            new Employee("John", "HR", 32, 2000),
            new Employee("Mike", "IT", 28, 4000),
            new Employee("Kate", "IT", 35, 3500),
            new Employee("Bob", "HR", 24, 1800),
            new Employee("Alex", "Finance", 40, 5000),
            new Employee("Tom", "IT", 22, 2500)
        );
    
        // System.out.println(employees.stream()
        // .filter(e -> (("IT").equals(e.getDepartment()) && e.getSalary() > 2500))
        // .sorted(Comparator.comparing(Employee::getSalary)).map(Employee::getName).toList());

        // System.out.println(employees.stream()
        //     .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())))
        // );

        // System.out.println(employees.stream()
        //     .collect(Collectors.groupingBy(
        //         Employee::getDepartment, 
        //         Collectors.averagingDouble(Employee::getSalary)
        //     ))
        // );

        // System.out.println(employees.stream().collect(Collectors.groupingBy(
        //     Employee::getDepartment,
        //     Collectors.filtering(p -> p.getAge() > 25, Collectors.counting())
        // )));

        // System.out.println(employees.stream().collect(Collectors.groupingBy(
        //     Employee::getDepartment,
        //     Collectors.collectingAndThen(
        //         Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
        //         p -> p.map(Employee::getName)
        //     )
        // )));

        // System.out.println(employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().map(p-> p.getName()));

        List<List<String>> departments = List.of(
            List.of("Anna", "John"),
            List.of("Mike", "Kate"),
            List.of("Bob", "Tom")
        );

        // System.out.println(departments.stream().flatMap(d-> d.stream()).toList());

        List<Integer> numbers2 = List.of(10, 20, 30, 40, 50);
        // System.out.println(numbers2.stream().anyMatch(n -> n > 40));
        // System.out.println(numbers2.stream().allMatch(n -> n > 5));
        // System.out.println(numbers2.stream().noneMatch(n -> n < 0));

        // System.out.println(names.stream().filter(n -> n.length() > 5).findFirst());
        // System.out.println(names.stream().filter(n -> n.length() > 4).findAny().orElse("Not found"));
    
    }
}