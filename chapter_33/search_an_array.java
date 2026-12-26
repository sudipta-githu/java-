package chapter_33;

import java.util.Scanner;

public class search_an_array {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int[] numbers = {1, 3, 4, 7, 2, 9};
        String[] fruits = {"apple", "orange", "banana"};
        boolean isFound = false;
        String target;


        System.out.println("Enter a fruit to search for: ");
        target = scanner.nextLine();

        for(int i = 0; i < fruits.length; i++){
            if(fruits[i].equals(target)){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }

        if(!isFound){
            System.out.println("Element not found in the array");
        }

        scanner.close();
    }
    
}
