package chapter_35;

public class two_d_arrays {

    public static void main(String[] args) {
        
        
        String[][] groceries = {{"apple", "orange", "banana"},
                                {"potato", "onion", "carrot"},
                                {"chicken", "pork", "fish"}};

        groceries[2][2] = "eggs";


        for(String[] foods : groceries){
            for(String food : foods){
                System.out.println(food + " ");
            }
            System.out.println();
        }

    }
    
}
