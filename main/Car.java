package main;

public class Car extends Transport implements Comparable<Car> {
    public Car(float speed, String color, int weight, byte[] coordinates){
        super(speed, color, weight, coordinates);
    }

    @Override
    public void moveObject() {
        System.out.println("Car is moving");
    }

    @Override
    public void stopObject() {
       System.out.println("Car stopped");
    }

    @Override
    public int compareTo(Car o) {
        return Integer.valueOf((int) (this.getSpeed() - o.getSpeed()));
    }

}
