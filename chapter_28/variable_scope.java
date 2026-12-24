package chapter_28;

public class variable_scope {

    static int x = 3; //CLASS no usages

    public static void main(String[] args) {
        

        int x = 1; //LOCAL

        System.out.println(x);

        doSomething();
    }
    static void doSomething(){

        int x = 2; //LOCAL

        System.out.println(x);
    }
    
}
