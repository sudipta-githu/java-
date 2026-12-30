package chapter_35;

public class two_d_arrays_ex_1 {

    public static void main(String[] args) {
        
        char[][] telephone = {{'1', '2', '3'},
                                {'4', '5', '6'},
                                {'7', '8','9'},
                                {'*','0','#'}};

        for(char[] row : telephone){
            for(char number : row){
                System.out.print(number + " ");
            }
            System.out.println();
        }                        
    }
    
}
