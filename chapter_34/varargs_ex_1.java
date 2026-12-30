package chapter_34;

public class varargs_ex_1 {

    public static void main(String[] args) {
        
        System.out.println(average());
    }

    static double average(double... numbers){
        double sum = 0;

        if(numbers.length == 0){
            return 0;
        }

        for(double number : numbers){
            sum += number;
        }

        return sum / numbers.length;
    }
    
}
