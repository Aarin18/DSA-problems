class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public boolean solve(char[][] board){

        //every cell
        for(int i = 0; i < 9 ; i++){
            for(int j = 0; j < 9 ; j++){

                //empty cels
                if(board[i][j] == '.'){

                    for(char ch = '1' ; ch <= '9'; ch++){
                        if(isValide(board, i, j, ch)){
                            
                            //place the numberss
                            board[i][j] = ch;

                            if(solve(board)){
                                return true;
                            }
                            board[i][j] = '.';
                        }
                    }
                    //No numbess are works
                    return false;
                }
            }
        }
        //All set
        return true;

    }
    //for rows, cols, and the 3 X 3

    public boolean isValide(char[][] board, int row, int col, char ch){

        for(int i = 0; i < 9; i++){

            //rows
            if(board[row][i] == ch){
                return false;
            }

            //cols
            if(board[i][col] == ch){
                return false;
            }

            //3 x 3
            int r = 3 * (row / 3) + i / 3;
            int c = 3 * (col / 3) + i % 3;

            if(board[r][c] == ch){
                return false;
            }
        }
        return true;
    }

}