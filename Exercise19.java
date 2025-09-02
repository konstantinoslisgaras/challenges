package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise19 {

    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};

        System.out.println(Arrays.toString(sumIndexes(numbers, 18)));
        System.out.println(Arrays.toString(sumIndexes(numbers, 17)));
        System.out.println(Arrays.toString(sumIndexes(numbers, 1)));
    }

    static int[] sumIndexes(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
