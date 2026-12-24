package chapter_29;

import java.util.Scanner;

public class banking_program {

    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
         
       double balance = 0;
       boolean isRunning = true;
       int choice;

       while (isRunning) {

        System.out.println("*****************");
       System.out.println("BANKING PROBLEM");
       System.out.println("*****************");
       System.out.println("1. Show Balance");
       System.out.println("2. Deposit");
       System.out.println("3. Withdraw");
       System.out.println("4. Exit");
       System.out.println("*****************");


       System.out.println("Enter your choice (1-4): ");
       choice = scanner.nextInt();

       switch (choice) {
        case 1 -> showBlanece(balance);
        case 2 -> balance += deposit();
        case 3 -> balance -= withdraw(balance);
        case 4 -> isRunning = false;
        default -> System.out.println("INVALID CHOICE");
       }
    
        
       }

       System.out.println("****************************");
       System.out.println("Thank you! Have a nice day!");
       System.out.println("****************************");

      
       scanner.close();
    }
    static void showBlanece(double balance){
        System.out.println("*****************");
        System.out.printf("$%.2f\n", balance);
      }
      static double deposit(){

        double amount;

        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount <= 0){
            System.out.println("Amount can't be nagative");
            return 0;
        }
        else{
            return amount;
        }

      }

      static double withdraw(double balance){

            double amount;

            System.out.print("Enter amount to be withdrawn: ");
            amount = scanner.nextDouble();

            if(amount > balance){
                System.out.println("INSUFFICIENT FUNDS");
                return 0;
            }
            else if(amount <= 0){
                System.out.println("Amount can't be nagative");
                return 0;
            }
            else{
                return amount;
            }
            
        }
}
