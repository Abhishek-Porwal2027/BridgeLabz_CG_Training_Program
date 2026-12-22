public class TerrainMapSaddlePoint {
    public static void main(String[] args) {
        int[][] grid = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };
        int rows = grid.length;
        int cols = grid[0].length;
        boolean found = false;
        for (int i = 0; i < rows; i++) {
            int minCol = 0;
            for (int j = 1; j < cols; j++) {
                if (grid[i][j] < grid[i][minCol]) {
                    minCol = j;
                }
            }
            boolean isSaddlePoint = true;
            for (int k = 0; k < rows; k++) {
                if (grid[k][minCol] > grid[i][minCol]) {
                    isSaddlePoint = false;
                    break;
                }
            }
            if (isSaddlePoint) {
                System.out.println("Saddle Point: " +
                    grid[i][minCol] +
                    " at (Row " + (i + 1) +
                    ", Col " + (minCol + 1) + ")");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}
