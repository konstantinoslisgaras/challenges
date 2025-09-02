package gr.aueb.cf.ch10summertests;

public class Exercise4 {

    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {9, 8, 9}
        };
        System.out.println(diagonals(grid));
    }

    static int diagonals(int[][] grid) {
        int diagonal1 = 0, diagonal2 = 0;
        diagonal1 = grid[0][0] + grid[1][1] + grid[2][2];
        diagonal2 = grid[0][2] + grid[1][1] + grid[2][0];

        return Math.abs(diagonal1 - diagonal2);
    }
}