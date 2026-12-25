package chapter_31;

import java.util.Arrays;

public class ex_1_arrays {

    public static void main(String[] args) {
        
        String[] fruits = {"apple", "orange", "banana", "coconut"};

        // fruits[0] = "pineapple";
        // int numOfFruits = fruits.length;

        // Arrays.sort(fruits);
        Arrays.fill(fruits, "pineapple");


        for(String fruit : fruits){
            System.out.println(fruit);
        }

    }
    
}
