package main;

public abstract class Transport implements ILights{
    private float speed;
    private String color;
    private int weight;
    private byte[] coordinates;
    public Engine engine = new Engine();

    private boolean lights = false;

    public class Engine {
        private boolean isReady;
        private int km;

        public void setValues(boolean isReady, int km) {
            this.isReady = isReady;
            this.km = km;
        }
        
        public void info(){
            if (isReady) 
                System.out.println("Engine is ready.");
            else
                System.out.println("Engine is damaged. He has already driven " + km + "km.");
        } 
    }

    public Transport(float speed, String color, int weight, byte[] coordinates) {
        this.speed = speed;
        this.color = color;
        this.weight = weight;
        this.coordinates = coordinates;
        this.getValues();
    }

    public String getValues(){
        String info = "Speed: " + this.speed + ". Color: " + this.color + ". Weight: "+ weight + ". Coordinates: ";
        if(this.coordinates.length > 0) {
            for(byte coord : coordinates) {
                info += coord + ", ";
            }
        }
        return info;
    }

    public float getSpeed(){
        return this.speed;
    }
    
    public float getWeight(){
        return this.weight;
    }

    public abstract void moveObject();
    public abstract void stopObject();

    @Override
    public void setLight(boolean data) {
        this.lights = data;
    }

    @Override
    public void lightInfo() {
        if (lights)
            System.out.println("Lights is on");
        else 
            System.out.println("Light is off");
    }
}
