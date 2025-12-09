package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = getSizeArray(scanner);
        if(size <= 0){
            System.out.println("Input error. Size <= 0");
            return;
        }

        int [] array = getArray(scanner, size);
        int counter = 0;
        int i = 0;
        while (i < array.length){
            if(sameFirstLast(array[i])) counter++;
            i++;
        }

        if(counter == 0){
            System.out.println("There are no such elements");
        } else {
            int [] result_array = new int[counter];
            int j = 0;
            int c = 0;
            while (j < array.length){
                if(sameFirstLast(array[j])){
                    result_array[c] = array[j];
                    c++;
                }
                j++;
            }

            for (int k = 0; k < result_array.length; k++){
                System.out.print(result_array[k] + " ");
            }
        }
    }

    public static int getSizeArray(Scanner scanner){
        boolean valid = false;
        int number = 0;
        while (!valid) {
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

    public static int[] getArray(Scanner scanner, int size){
        int [] array = new int[size];
        for(int i = 0; i < array.length; i++){
            try{
                array[i] = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.next();
                i--;
            }
        }
        return array;
    }

    public static boolean sameFirstLast(int number){
        number = Math.abs(number);
        int last = number % 10;
        int first = number;
        while(first >= 10){
            first /= 10;
        }
        return first == last;
    }
}