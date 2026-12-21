package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
// import java.util.ArrayList;
// import java.util.Scanner;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Main {
    
    public static void main(String[] args) {
        // Scanner scan = new Scanner(System.in);
        // // String text = scan.nextLine();
        // // System.out.println(text);
        // int num = scan.nextInt();
        // System.out.println(num);

        // Collections

        // ArrayList<Short> nums = new ArrayList<>();
        // nums.add((short)56);
        // short num = 45;
        // nums.add(num);

        // // for(int i = 0; i < nums.size(); i++)
        // //     System.out.println(nums.get(i));
        // for(short item : nums)
        //     System.out.println(item);

        // // LinkedList
        // LinkedList<Float> numbers = new LinkedList<>();
        // numbers.add(5.05f);
        // numbers.add(2.05f);
        // numbers.add(3.15f);
        // numbers.addFirst(1.2f);
        // // for (Float num : numbers)
        // //     System.out.println(num);
        // numbers.stream().map(x -> x + 1).filter(x -> x > 3).forEach(System.out::println);

        // Car and Track
        Car car = new Car(300.5f, "black", 2000, new byte[] {1, 0, 0});
        // Track track = new Track(100.5f, "white", 5000, new byte[] {0, 1, 0}, true);
        
        ArrayList<Car> cars = new ArrayList<>();
        cars.add(car);
        cars.add(new Car(420.8f, "black", 2100, new byte[] {1, 0, 0}));
        cars.add(new Car(270.5f, "black", 1600, new byte[] {1, 0, 0}));

        // Collections.sort(cars);
        
        MaxWeightCarComparator weightCarComparator = new MaxWeightCarComparator();
        Collections.sort(cars, weightCarComparator);
        
        cars.stream().forEach(x -> System.out.println(x.getValues()));

        // car.engine.setValues(false, 1000);
        // track.engine.setValues(true, 1);
        // car.engine.info();
        // track.engine.info();

        // Car flyCar = new Car(300.5f, "white", 2000, new byte[] {1, 0, 10}) {
        //     @Override
        //     public String getValues() {
        //         return "Fly car";
        //     };

        //     @Override
        //     public void moveObject() {
        //         System.out.println("Object is flying");
        //     }
        // };

        // System.out.println(flyCar.getValues());
        // flyCar.moveObject();

        // car.lightInfo();
        // car.setLight(true);
        // car.lightInfo();
        
        // // System.out.println(car.getValues());
        // // System.out.println(track.getValues());
        // // track.moveObject();

        // GenericClass <String> stringBox = new GenericClass<>();
        // stringBox.setValue("Hello");

        // GenericClass <Integer> intBox = new GenericClass<>();
        // intBox.setValue(5);

        // System.out.println(stringBox.getValue() + ", " + intBox.getValue());

         List<String> products1 = List.of(
            "Apple", "Banana", "Apple",
            "Orange", "Banana", "Apple",
            "Kiwi", "Orange"
        );

        Map<String, Integer> map = new HashMap<>();

        products1.forEach(item -> map.merge(item, 1, (old,n) -> old + n));
        System.out.println(map);

        List<String> students = List.of(
            "Anna", "Bob", "Alex",
            "Maria", "Andrew", "Max",
            "Alice"
        );
        Map<Character, ArrayList<String>> resultStudents = new HashMap<>();

        students.forEach(item -> 
            resultStudents.computeIfAbsent(item.charAt(0), k -> new ArrayList<>()).add(item));

        System.out.println(resultStudents);

        Map<String, Integer> scores = new HashMap<>();

        scores.put("Anna", 85);
        scores.put("Bob", 70);
        scores.put("Alex", 90);
        scores.put("Maria", 65);

        scores.computeIfPresent("Anna", (k,v) -> v + 10);
        scores.computeIfPresent("Bob", (k,v) -> v - 5);
        scores.computeIfPresent("Maria", (k,v) -> v * 2);
        scores.computeIfPresent("John", (k,v) -> v + 2);

        System.out.println("scores: " +scores);

        List<String> sales = List.of(
            "Laptop", "Phone", "Laptop",
            "Tablet", "Phone", "Laptop",
            "Phone"
        );

        Map <String, Integer> salesMap = new HashMap<>();
        sales.forEach(item -> {
                salesMap.computeIfAbsent(item, (k) -> 0);
                salesMap.computeIfPresent(item, (k,v)-> v + 1);
            }
        );
        salesMap.compute("Laptop", (k,v) -> v+5);
        System.out.println("salesMap: " + salesMap);
    }
}
