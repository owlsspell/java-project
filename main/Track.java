package main;

public class Track extends Transport{

    private boolean isLoaded;

    public Track(float speed, String color, int weight, byte[] coordinates, boolean isLoaded){
        super(speed, color, weight, coordinates);
        this.isLoaded = isLoaded;
    }

    public boolean getLoaded() {
        return this.isLoaded;
    }
}
