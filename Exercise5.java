package gr.aueb.cf.ch10summertests;

public class Exercise5 {

    static final char SPACE = ' ';
    static final char HASH = '#';

    public static void main(String[] args) {
        staircase(4);
        staircase(10);
    }
    /*
       #
      ##
     ###
    ####
     */
    static void staircase(int n) {
        for (int i = 0; i < n; i++) {
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(SPACE);
            }
            for (int h = 0; h < i + 1; h++) {
                System.out.print(HASH);
            }
            System.out.println();
        }
    }
}
