import java.util.Arrays;
public class SpiralClockwiseWarehouse {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;
        int[] spiral = new int[grid.length * grid[0].length];
        int index = 0;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                spiral[index++] = grid[top][i];
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                spiral[index++] = grid[i][right];
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    spiral[index++] = grid[bottom][i];
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    spiral[index++] = grid[i][left];
                }
                left++;
            }
        }
        System.out.println("Spiral Order: " +
                Arrays.toString(spiral));
    }
}
