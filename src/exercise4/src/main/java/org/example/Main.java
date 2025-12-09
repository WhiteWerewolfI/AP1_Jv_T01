package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        if (number <= 0){
            System.out.println("Input error. Size <= 0");
        }else {
            int counter = 0;
            int sum = 0;
            int[] array = new int[number];

            for (int i = 0; i < array.length; i++) {
                try {
                    array[i] = scanner.nextInt();
                    if (array[i] < 0) {
                        sum += array[i];
                        counter++;
                    }
                } catch (Exception e) {
                    System.out.println("Could not parse a number. Please, try again");
                    scanner.next();
                    i--;
                }
            }

            if (counter == 0) {
                System.out.println("There are no negative elements");
            } else {
                int average = sum / counter;
                System.out.println(average);
            }
        }
    }
}