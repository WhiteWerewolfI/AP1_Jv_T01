package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = check_number(scanner);
        List <User> array_user = get_list_users(scanner, number);

        Stream <String> userStream = array_user.stream().filter(user -> user.get_age() >= 18).map(User::get_name).collect(Collectors.joining(", ")).lines();
        userStream.forEach(System.out::print);

    }

    public  static int check_number(Scanner scanner){
        boolean valid = false;
        int number = 0;
        while(!valid) {
            try {
                number = scanner.nextInt();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.next();
            }
        }
        return number;
    }

    public static List <User> get_list_users(Scanner scanner, int number) {
        List<User> array_user = new ArrayList<>(number);
        for (int i = 0; i < number; i++) {
            String name = scanner.nextLine();
            int age = 0;
            boolean valid = false;
            while(!valid) {
                try {
                    age = scanner.nextInt();
                    scanner.nextLine();
                    valid = true;
                } catch (Exception e) {
                    System.out.println("Could not parse a number. Please, try again");
                    scanner.next();
                }
            }
            if (age <= 0){
                System.out.println("Incorrect input. Age <= 0");
                i--;
            } else {
                User user = new User();
                user.set_name(name);
                user.set_age(age);
                array_user.add(user);
            }
        }
        return  array_user;
    }
}