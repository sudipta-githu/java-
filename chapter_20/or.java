package chapter_20;
import java.util.Scanner;

public class or {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String username;

        System.out.println("Enter your new username: ");
        username = sc.nextLine();

        if(username.length() < 4 || username.length() > 12){
            System.out.println("Username must be between 4-12 characters");
        }
        else if (username.contains(" ") || username.contains("_")) {
            System.out.println("Username must not contain spaces or underscores");
            
        }
        else{
            System.out.println("welcome " + username);
        }
        sc.close();

    }
    
}
