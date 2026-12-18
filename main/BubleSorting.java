package main;

import java.util.Arrays;

public class BubleSorting {
    public static void main(String[] args) {
        int[] numbers = {1,14,10,5,20,7};

        for (int i = 0; i < numbers.length-1; i++){
            for (int j = 0; j < numbers.length-1-i; j++){

                if (numbers[j] > numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1]= temp;
                }
            }
        }

        System.out.println(Arrays.toString(numbers));
    }
    
}