class Solution {
    public boolean checkValidGrid(int[][] grid) {

        int n = grid.length;

        if (grid[0][0] != 0) {
            return false;
        }

        int prevRow = 0;
        int prevCol = 0;

        for (int num = 1; num < n * n; num++) {

            int currRow = -1;
            int currCol = -1;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (grid[i][j] == num) {
                        currRow = i;
                        currCol = j;
                    }

                }
            }

            int rowDiff = Math.abs(currRow - prevRow);
            int colDiff = Math.abs(currCol - prevCol);

            if (!((rowDiff == 2 && colDiff == 1) ||
                  (rowDiff == 1 && colDiff == 2))) {
                return false;
            }

            prevRow = currRow;
            prevCol = currCol;
        }

        return true;
    }
}