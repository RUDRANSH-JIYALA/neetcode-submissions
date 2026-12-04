
class Solution {
    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private Node build(int[][] grid, int row, int col, int size) {
        int val = grid[row][col];
        boolean same = true;

        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                if (grid[i][j] != val) {
                    same = false;
                    break;
                }
            }
            if (!same) break;
        }

        if (same) {
            return new Node(val == 1, true);
        }

        Node root = new Node(true, false);

        int half = size / 2;

        root.topLeft = build(grid, row, col, half);
        root.topRight = build(grid, row, col + half, half);
        root.bottomLeft = build(grid, row + half, col, half);
        root.bottomRight = build(grid, row + half, col +half, half);

        return root;
    }
}
