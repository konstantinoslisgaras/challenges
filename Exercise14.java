package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise14 {

    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        System.out.println(isAnagram(s1, s2));
    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        if (!(s1.length() == s2.length())) return false;
        if (s1.equals(s2)) return true;

        char[] ch1 = s1.toLowerCase().toCharArray();
        char[] ch2 = s2.toLowerCase().toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        for (int i = 0; i < ch1.length; i++) {
            if (!(ch1[i] == ch2[i])) return false;
        }

        return true;
    }
}