package gr.aueb.cf.ch10summertests;

public class Exercise10 {

    public static void main(String[] args) {
        int[] arr = {12, 4, 33, 7, 18};
        System.out.println(maxIndex(arr));
        System.out.println(maxValue(arr));
    }

    protected static int maxIndex(int[] arr) {
        int max = arr[0];
        int index = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }
        return index;
    }

    protected static int maxValue(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}
