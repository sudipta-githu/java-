package chapter_24;

public class ex_1_break_continue {

    public static void main (String array[]){

        // break = break out of a loop (STOP)
        // continue = skip current interation of a loop (SKIP)

        for(int i = 0; i<10; i++){
            if(i == 5){
                continue;
            }
            System.out.println(i + " ");
        }
    }
    
}
