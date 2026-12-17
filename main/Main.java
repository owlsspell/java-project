package main;

import java.util.ArrayList;
import java.util.Collections;
// import java.util.ArrayList;
// import java.util.Scanner;
import java.util.LinkedList;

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
    }
}
