package chapter_21;

import java.util.Scanner;

public class while_ex_2 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int age = 0;

        System.out.println("Enter your age: ");
        age = scanner.nextInt();

        while (age < 0) {
            System.out.println("Your age can't be nagative");
            System.out.println("Enter your age: ");
            age = scanner.nextInt();
            
        }

        System.out.println("You are " + age + "year old");
        scanner.close();
    }
    
}
