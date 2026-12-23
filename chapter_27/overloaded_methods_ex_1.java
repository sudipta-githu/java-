package chapter_27;

public class overloaded_methods_ex_1 {

    public static void main(String[] args) {
        
        // overloaded methods = methods taht share the same name,
        //                      but differnt parameters
        //                      signature = name + parameters

        String pizza = bakePizza("flat bread", "mozzarella", "pepperoni");

        System.out.println(pizza);

    }
    static String bakePizza(String bread){
        return bread + " pizza";
    }
    static String bakePizza(String bread, String cheese){
        return cheese + " " + bread + " pizza";
    }
    static String bakePizza(String bread, String cheese, String topping){
        return topping + " " + cheese + " " + bread + " pizza";
    }
    
}
