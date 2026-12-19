package chapter_21;

import java.util.Scanner;

public class while_ex_3 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int number = 0;


        // stander while start 

        // String name = "";
        // while(name.isEmpty()){
        //     System.out.println("Enter your name: ");
        //     name = scanner.nextLine();

        // }
        // System.out.println("Hello " + name);

        // stander while end 


        do{
            System.out.println("Enter a number between 1 - 10: ");
            number = scanner.nextInt();

        }while(number < 1 || number > 10);

        System.out.println("You picked " + number);

        scanner.close();
    }
    
}
