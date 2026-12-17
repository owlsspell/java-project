package main;

import java.util.Comparator;

public class MaxWeightCarComparator implements Comparator<Car> {

    @Override
    public int compare(Car arg0, Car arg1) {
        return Integer.valueOf((int) (arg0.getWeight() - arg1.getWeight()));
    }
    
}
