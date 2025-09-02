package gr.aueb.cf.ch10summertests;

import java.util.ArrayList;
import java.util.List;

public class Exercise15 {

    public static void main(String[] args) {

        System.out.println(removeDuplicates("aaa bbb ccc"));
        System.out.println(removeDuplicates("Konstantinos"));
        System.out.println(removeDuplicates("Hello World!"));
    }

    private static String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        List<Character> charList = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                sb.append(s.charAt(i));
            } else if (!(charList.contains(s.charAt(i)))) {
                charList.add(s.charAt(i));
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
