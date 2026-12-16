package main;

public class Track extends Transport{

    private boolean isLoaded;

    public Track(float speed, String color, int weight, byte[] coordinates, boolean isLoaded){
        super(speed, color, weight, coordinates);
        this.isLoaded = isLoaded;
    }

    @Override
     public String getValues(){
        String info = super.getValues();
        return info + "Track is loaded: " + this.getLoaded();
    }

    public boolean getLoaded() {
        return this.isLoaded;
    }
}
