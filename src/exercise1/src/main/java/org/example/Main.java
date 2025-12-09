package org.example;

import java.util.Locale;
import java.util.Scanner;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Main {
    public static void main(String[] args) {
        Point A = new Point();
        A.set(read_coordinates(), read_coordinates());
        Point B = new Point();
        B.set(read_coordinates(), read_coordinates());
        Point C = new Point();
        C.set(read_coordinates(), read_coordinates());

        double A_B = sqrt(pow((B.getX() - A.getX()), 2) + pow((B.getY() - A.getY()), 2));
        double B_C = sqrt(pow((C.getX() - B.getX()), 2) + pow((C.getY() - B.getY()), 2));
        double A_C = sqrt(pow((C.getX() - A.getX()), 2) + pow((C.getY() - A.getY()), 2));
        if ((A_B < B_C + A_C) && (A_C < B_C + A_B) && (B_C < A_C + A_B)) {
            double P = A_B + A_C + B_C;
            System.out.printf("Perimeter: %5.3f%n", P);
        } else {
            System.out.println("It's not a triangle");
        }
    }

    public static double read_coordinates(){
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);
        double check_point_coordinate = 0;
        boolean valid = false;
        while (!valid) {
            try {
                check_point_coordinate = scanner.nextDouble();
                valid = true;
            } catch (Exception e) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.nextLine();
            }
        }
        return check_point_coordinate;
    }
}