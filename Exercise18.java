package gr.aueb.cf.ch10summertests;

public class Exercise18 {

    public static void main(String[] args) {
        System.out.println(replaceSpaces("Hello world, how are you?"));
    }

    protected static String replaceSpaces(String s) {
        return s.replaceAll("\\s+", "%20");
    }
}
