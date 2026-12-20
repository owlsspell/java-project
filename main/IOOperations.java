package main;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class IOOperations {

    public static void main(String[] args) throws Exception {

        FileInputStream inputStream = new FileInputStream("D:\\programming\\java_projects\\main\\data.txt");
        FileOutputStream outputStream = new FileOutputStream("D:\\\\programming\\\\java_projects\\\\main\\\\result.txt");

        System.out.println(inputStream.available());

        while (inputStream.available() > 0) {
            int data = inputStream.read();
            outputStream.write(data);
        }

        inputStream.close();
        outputStream.close();
        
    }

    
}