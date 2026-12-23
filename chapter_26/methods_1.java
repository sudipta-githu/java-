package chapter_26;

public class methods_1 {

    public static void main(String[] args) {
        
        int age = 117;

        if(ageCheck(age)){
            System.out.println("You may sign up!");
        }
        else{
            System.out.println("You must be 18+ to sign up");
        }

        String fullName = getFullName("Spongebob", "Squarepants");
        System.out.println(fullName);

        double result = square(4);
        System.out.println(result);

        System.out.println(cube(4));
    }
    static void happyBirthday(String naem, int age){{
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!\n", naem);
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday to you!\n");
    }}
    static double square(double number){
        return number * number;
    }
    static  double cube(double number){
        return number * number * number;
    }
    static  String getFullName(String first, String last){
        return first + " " + last;
    }
    static boolean ageCheck(int age){
        if(age >= 18){
            return true;
        }
        else{
            return false;
        }
    }


    
}
