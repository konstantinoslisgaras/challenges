package gr.aueb.cf.ch10summertests;

public class Exercise6 {

    public static void main(String[] args) {
        int[] arr1 = {1, -2, 0, 3, 0, -4};
        int[] arr2 = {1, -2, 0, 3, 0, -4, -5, -14, -8};
        percentages(arr1);
        percentages(arr2);
    }

    static void percentages(int[] arr) {

        if (arr == null || arr.length < 3) {
            System.out.println("Invalid array");
            return;
        }

        int[] percentagesArr = new int[3];
        int totalCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) percentagesArr[0]++;
            else if (arr[i] < 0) percentagesArr[1]++;
            else percentagesArr[2]++;
            totalCount++;
        }

        System.out.printf("%.6f // Positives %d/%d%n", ((double) percentagesArr[0] / totalCount),percentagesArr[0], totalCount);
        System.out.printf("%.6f // Negatives %d/%d%n", ((double) percentagesArr[1] / totalCount),percentagesArr[1], totalCount);
        System.out.printf("%.6f // Zeroes %d/%d%n", ((double) percentagesArr[2] / totalCount),percentagesArr[2], totalCount);
    }
}
