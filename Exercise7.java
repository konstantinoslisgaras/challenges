package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise7 {

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7, 9};
        int[] arr2 = {1, 1, 1, 1, 1};
        minMaxSum(arr1);
        minMaxSum(arr2);
    }

    static void minMaxSum(int[] arr) {
        Arrays.sort(arr);
        int min = 0, max = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            min += arr[i];
        }
        for (int i = 1; i < arr.length; i++) {
            max += arr[i];
        }

        System.out.println(min + " " + max);
    }
}