package org.example;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        String path = scanner.nextLine();
        File file = new File(path);
        if(!file.exists()){
            System.out.println("Input error. File doesn't exist");
            return;
        }

        try(Scanner filescanner = new Scanner(file).useLocale(Locale.ENGLISH)) {

            if (!filescanner.hasNextInt()) {
                System.out.println("Input error. Size <= 0");
                return;
            }

            int size = filescanner.nextInt();

            if (size <= 0) {
                System.out.println("Input error. Size <= 0");
                return;
            }

            double [] array = new double[size];
            int counter = 0;
            while(filescanner.hasNext() && counter < size) {
                try {
                    array[counter] = filescanner.nextDouble();
                    counter++;
                } catch (Exception e) {
                    filescanner.next();
                }
            }

            if(counter < size){
                System.out.println("Input error. Insufficient number of elements");
                return;
            }

            double max = array[0];
            double min = array[0];

//            System.out.println(size);
            for (int i = 0; i < array.length; i++){
                if(max < array[i]){
                    max = array[i];
                } else if (min > array[i]) {
                    min = array[i];
                }
//                System.out.print(array[i] + " ");
            }

            FileWriter filewriter = new FileWriter("result.txt");
            filewriter.write(min + " " + max);
            System.out.print("\n" + "Saving min and max values in file");
            filewriter.close();


        } catch (Exception e) {
            System.out.println("Input error. File doesn't exist");
        }
    }
}