package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        boolean valid = false;
        while (!valid) {
            try{
                number = scanner.nextInt();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                scanner.next();
            }
        }
        List<String> stringList = new ArrayList<>();
        int i = 0;
        while (i < number){
            String str = scanner.nextLine();
            stringList.add(str);
            i++;
        }

        String part = scanner.nextLine();
        List <String> result = new ArrayList<>();
        for (int j = 0; j < stringList.size(); j++){
            if(filter(stringList.get(j), part)){
                result.add(stringList.get(j));
            }
        }

        for (int r = 0; r < result.size(); r++){
            if (r == result.size() - 1){
                System.out.print(result.get(r));
            }else{
                System.out.print(result.get(r) + ", ");
            }
        }

    }

    public static boolean filter (String str ,String part){
        boolean valid = true;
            if(!str.contains(part)){
                valid = false;
            }
        return valid;
    }
}