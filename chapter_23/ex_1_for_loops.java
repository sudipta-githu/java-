package chapter_23;

import java.util.Scanner;

public class ex_1_for_loops {

    public static void main(String[] args) throws InterruptedException {
        
        // for loop = execute some code a CERTAIN amount of times

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many seconds to countdown from?: ");
        int start = scanner.nextInt();

        for(int i = start; i > 0; i--){
            System.out.println(i);
            Thread.sleep(100);
        }

        System.out.println("HAPPY NEW YEAR!");

        scanner.close();
    }
    
}
