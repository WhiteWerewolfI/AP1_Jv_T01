package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.println("Input error");
            return;
        }

        int number = scanner.nextInt();
        int before_number = number;
        boolean valid = false;
        int counter = 0;

        do{
            try{
                number = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("The sequence is ordered in ascending order");
                return;
            }
            if(before_number < number){
                before_number = number;
            } else {
                valid = true;
            }
            counter++;
        }while(!valid);

        System.out.println("The sequence is not ordered from the ordinal number of the number " + counter);
    }
}