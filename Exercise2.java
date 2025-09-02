package gr.aueb.cf.ch10summertests;

public class Exercise2 {

    public static void main(String[] args) {
        int[] arr1 = {3, 7, 1, 9};
        System.out.println(sum(arr1));
    }

    private static int sum(int[] arr) {
        int sum = 0;
        for (int el : arr) {
            sum += el;
        }
        return sum;
    }
}
