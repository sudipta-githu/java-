package chapter_20;

public class logical_operators {

    public static void main(String[] args) {
        
        double temp = 77;

        boolean isSunny = true;

        if(temp <= 30 && temp >= 0 && isSunny){
            System.out.println("the weather is good");
            System.out.println("it is sunny outside");
        }
        else if (temp <=30 && temp >= 0 && !isSunny) {
            System.out.println("The weather is good");
            System.out.println("It is cloudy outside");
        }
        else if (temp <= 30 || temp >= 0) {
            System.out.println("The weather is bad");
        }

    }
    
}
