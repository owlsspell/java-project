package main;

public class Transport {
    private float speed;
    private String color;
    private int weight;
    private byte[] coordinates;

    public Transport(float speed, String color, int weight, byte[] coordinates) {
        this.speed = speed;
        this.color = color;
        this.weight = weight;
        this.coordinates = coordinates;
        this.getValues();
    }

    public void getValues(){
        System.out.print("Speed: " + this.speed + ". Color: " + this.color + ". Weight: "+ weight + ". Coordinates: ");
        if(this.coordinates.length > 0) {
            for(byte coord : coordinates) {
                System.out.print(coord + ", ");
            }
        }
        System.out.print("\n");
    }
}
