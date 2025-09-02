package gr.aueb.cf.ch10summertests;

import java.util.Arrays;

public class Exercise20 {

    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(Arrays.toString(offsetArray(arr, -2)));
        System.out.println(Arrays.toString(offsetArray(arr, 4)));
    }

    static int[] offsetArray(int[] arr, int offset) {
        int l = arr.length;
        if (l == 1) return new int[]{arr[0]};
        if (arr == null || l < 1) return new int[]{-1};

        int[] arrayToReturn = new int[l];

        offset = offset % l;
        if (offset < 0) {
            offset = offset + l;
        }

        for (int i = 0; i < l; i++) {
            arrayToReturn[(i + offset) % l] = arr[i];
        }
        return arrayToReturn;
    }
}
