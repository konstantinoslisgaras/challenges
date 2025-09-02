package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise8 {

    public static void main(String[] args) {
        int[] arr1 = {1, 5, 14, 5, 8, 1, 14, 8, 5, 7, 14, 8, 7, 7, 7, 14, 1};

        int counter = maxCandles(arr1);
        System.out.println(counter);
    }


    protected static int maxCandles(int[] arr) {
        Arrays.sort(arr);
        int counter = 1;
        int max = arr[arr.length - 1];

        for (int i = arr.length - 2; i > 0; i--) {
            if (arr[i] == max) {
                counter++;
            } else break;
        }
        return counter;
    }
}
