package chapter_10;

public class printf_1 {

    public static void main(String[] args) {
        
        // printf() = is a method used to format output

        // %[flags][width][.precision][specifier-character]

        // [width]

        // 0 = zero padding
        // number = right justified padding
        // nagative number = left justified padding

        int id1 = 1;
        int id2 = 33;
        int id3 = 555;
        int id4 = 7777;

        System.out.printf("%-4d\n", id1);
        System.out.printf("%-4d\n", id2);
        System.out.printf("%-4d\n", id3);
        System.out.printf("%-4d\n", id4);
    }
    
}
