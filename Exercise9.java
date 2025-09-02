package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise9 {

    public static void main(String[] args) {
        int[] arr1 = {10, 5, 20, 20, 4, 5, 2, 25, 1};
        System.out.println(Arrays.toString(recordBreakers(arr1)));
    }

    static int[] recordBreakers(int[] arr) {
        int[] arrayToReturn = new int[2];
        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                arrayToReturn[0]++;
            }
            if (arr[i] < min) {
                min = arr[i];
                arrayToReturn[1]++;
            }
        }
        return arrayToReturn;
    }
}