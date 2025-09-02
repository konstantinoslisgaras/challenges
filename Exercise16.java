package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise16 {

    public static void main(String[] args) {

        System.out.println(mostAppearances("Hello"));
        System.out.println(mostAppearances("Konstantinos"));
    }

    static char mostAppearances(String s) {
        int max = 1;
        int tempMax = 1;
        int index = 0;

        char[] charArray = s.toLowerCase().toCharArray();
        Arrays.sort(charArray);
        String sortedString = new String(charArray);

        for (int i = 1; i < s.length(); i++) {
            if (sortedString.charAt(i) == sortedString.charAt(i - 1)) {
                tempMax++;
                if (tempMax > max) {
                    max = tempMax;
                    index = i;
                }
            } else {
                tempMax = 1;
            }
        }
        return sortedString.charAt(index);
    }
}
