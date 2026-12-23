package chapter_26;

public class methods {

    public static void main(String[] args) {

        String name = "Patrick";
        int age = 39;

        happyBirthday(name, age);

    }

    static void happyBirthday(String naem, int age){{
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!\n", naem);
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday to you!\n");
    }}
    
}
