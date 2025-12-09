package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int order_fibonacci = read_and_check();
        try {
            if (order_fibonacci > 50){
                System.out.println("Too large n");
            } else {
                long number_fibonacci = fibonacci(order_fibonacci);
                System.out.println(number_fibonacci);
            }
        } catch (StackOverflowError | OutOfMemoryError e){
            System.out.println("Too large n");
        }
    }

    public static int read_and_check(){
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        boolean valid = false;

        while (!valid) {
            try {
                number = scanner.nextInt();
                if (number <= 0){
                    System.out.println("Please enter a positive integer");
                } else {
                    valid = true;
                }
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.nextLine();
            }
        }
        return number;
    }

    public static long fibonacci(int n){
        if (n == 1 || n == 2) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}