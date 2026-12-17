package chapter_16;

public class ternary_operator {

    public static void main(String[] args) {

        // 1st exemple
        // int number = 5;

        // String evenOrOdd = (number % 2 == 0) ? "EVEN" : "ODD";
        // 1st exemple end 

        // 2nd exemple
        // int hours = 1;

        // String timeOfDay = (hours < 12) ? "A.M." : "P.M.";
        // 2nd exemple end

        int income = 70000;

        double taxRate = (income >= 40000) ? 0.25 : 0.15;

        System.out.println(taxRate);
    }
    
}
