package gr.aueb.cf.ch10summertests;

public class Exercise17 {

    public static void main(String[] args) {
        System.out.println(isPalindrome("Anna"));
        System.out.println(isPalindrome("Anitina"));
        System.out.println(isPalindrome("you uoy"));
        System.out.println(isPalindrome("you ooy"));
    }

    static boolean isPalindrome(String s) {
        s = s.strip().toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            if (!(s.charAt(i) == s.charAt(s.length() -i - 1))) return false;
            if (i == s.length() / 2) break;
        }
        return true;
    }
}