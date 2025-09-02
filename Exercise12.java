package gr.aueb.cf.ch10summertests;

public class Exercise12 {

    public static void main(String[] args) {
        String s = "Konstantinos";
        System.out.println(reversed(s));
    }

    protected static String reversed(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }

        return sb.toString();
    }

}
