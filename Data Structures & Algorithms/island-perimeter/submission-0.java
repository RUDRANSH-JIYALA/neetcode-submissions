class Solution {
    public int islandPerimeter(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int perimeter = 0;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 1) {

                    for (int[] dir : directions) {
                        int nr = i + dir[0];
                        int nc = j + dir[1];

                        if (nr < 0 || nr >= rows ||
                            nc < 0 || nc >= cols ||
                            grid[nr][nc] == 0) {

                            perimeter++;
                        }
                    }
                }
            }
        }

        return perimeter;
    }
}