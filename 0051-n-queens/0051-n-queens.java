    class Solution {
        public List<List<String>> solveNQueens(int n) {
            List<List<String>> ans = new ArrayList<>();
            char[][] board = new char[n][n];

            for(int i = 0; i < n ; i++){
                Arrays.fill(board[i], '.');
            }
            solve(0, board, ans, n);

            return ans;

        }
        
        //for place the queen to each row
        void solve(int row, char[][] board, List<List<String>> ans , int n){
            if(row == n){
                List<String> temp = new ArrayList<>();

                for(int i = 0; i < n; i++){
                    temp.add(new String(board[i]));
                }
                ans.add(temp);
                return;
            }
            //for column

            for(int col = 0; col < n ; col++){
                if(isSafe(row,col,board,n)){
                    board[row][col] = 'Q';
                    solve(row + 1,board , ans, n);
                    board[row][col] = '.';
                }
            }

        }
        boolean isSafe(int row, int col, char[][] board, int n){
            for (int i = 0; i < row; i++) {
                
                if (board[i][col] == 'Q'){
                    return false;
                }
            }
            //left
            int i = row - 1;
            int j = col - 1;

            while(i >= 0 && j >= 0){
                if(board[i][j] == 'Q'){
                    return false;
                }
                i--;
                j--;
            }
            int i2 = row - 1;
            int j2 = col + 1;

            while(i2 >= 0 && j2 < n){
                if(board[i2][j2] == 'Q'){
                    return false;
                }
                i2--;
                j2++;
            }
            return true;
        }
    }