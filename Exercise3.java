package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise3 {

    public static void main(String[] args) {
        int[] arr1 = {50, 25, 14};
        int[] arr2 = {100, 25, 41};

        System.out.println(Arrays.toString(winner(arr1, arr2)));
    }

    public static int[] winner(int[] arr1, int[] arr2) {
        int[] arrToReturn = new int[2];

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] > arr2[i]) arrToReturn[0]++;
            if (arr1[i] < arr2[i]) arrToReturn[1]++;
        }
        return arrToReturn;
    }
}
