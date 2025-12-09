package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean valid = false;
        int number = 0;
        while(!valid){
            try {
                number = scanner.nextInt();
                valid = true;
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.nextLine();
            }
        }

        if(number >= 0) {
            int hh = number / 3600;
            int mm = (number % 3600) / 60;
            int ss = number % 60;

            System.out.printf("%02d:%02d:%02d%n", hh, mm, ss);
        } else {
            System.out.println("Incorrect time");
        }
    }
}