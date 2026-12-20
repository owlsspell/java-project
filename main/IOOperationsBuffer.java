package main;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Scanner;

public class IOOperationsBuffer {

    public static void main(String[] args) throws Exception {

        FileInputStream inputStream = new FileInputStream("D:\\programming\\java_projects\\main\\data.txt");
        FileOutputStream outputStream = new FileOutputStream("D:\\programming\\java_projects\\main\\result.txt");

        System.out.println(inputStream.available());

        byte[] buffer = new byte[10];
        while (inputStream.available() > 0) {
            int count = inputStream.read(buffer);
            System.out.println(buffer);
            System.out.println(count);
            outputStream.write(buffer, 0, count);
        }

        inputStream.close();
        outputStream.close();
        
    }

    
}