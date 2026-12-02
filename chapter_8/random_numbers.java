package chapter_8;

import java.util.Random;

public class random_numbers {
    
    public static void main(String[] args) {
        
        // 1st code start 

        // Random random = new Random();

        // int number;

        // number = random.nextInt();

        // System.out.println(number);

        // 1st code end 


        // 2nd code start 

        Random random = new Random();

        boolean isHeads;

        isHeads = random.nextBoolean();

        if(isHeads){
            System.out.println("HEADS");
        }
        else{
            System.out.println("TALIS");
        }

      // 2nd code end 


    }
}
