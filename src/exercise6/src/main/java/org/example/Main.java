package org.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);
        int size = getSizeArray(scanner);
        if(size <= 0){
            System.out.println("Input error. Size <= 0");
            return;
        }
        double [] array = getNumberArray(scanner, size);
        selectionSort(array);
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i] + " ");
        }
    }

    public static int getSizeArray(Scanner scanner){
        int number = 0;
        boolean valid = false;
        while(!valid){
            try {
                number = scanner.nextInt();
                valid = true;
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.nextLine();
            }
        }
        return number;
    }

    public static double[] getNumberArray(Scanner scanner, int size){
        double [] array = new double[size];
        for (int i = 0; i < array.length; i++){
            try {
                array[i] = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.next();
                i--;
            }
        }
        return array;
    }

    public static void selectionSort(double [] array) {
        int size = array.length;
        for(int i = 0; i < size-1; i++) {
            int minIndex = i;
            for(int j= i+1; j < size; j++) {
                if(array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            if(minIndex!=i) swap(array, i, minIndex);
        }
    }

    private static void swap(double[] array, int ind1, int ind2) {
        double tmp = array[ind1];
        array[ind1] = array[ind2];
        array[ind2] = tmp;
    }
}