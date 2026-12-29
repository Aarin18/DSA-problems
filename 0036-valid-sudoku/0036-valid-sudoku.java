class Solution {
    public boolean isValidSudoku(char[][] board) {
        //every cell

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9;j++){
                char ch = board[i][j];

                //ignor the empty ones

                if(ch == '.'){
                    continue;
                }

                HashSet<Character> row = new HashSet<>();
                HashSet<Character> col = new HashSet<>();
                HashSet<Character> box = new HashSet<>();

                //current row check
                for(int k = 0; k < 9; k++){
                    if(board[i][k] == ch){
                        if(!row.add(ch)){
                            return false;
                        }
                    }
                }
                
                //current column
                for(int k = 0; k < 9; k++){
                    if(board[k][j] == ch){
                        if(!col.add(ch)){
                            return false;
                        }
                    }
                }

                int startRow = (i / 3) * 3;
                int startCol = (j / 3) * 3;

                for(int r = startRow; r < startRow + 3; r++){
                    for(int c = startCol; c < startCol + 3; c++){
                        if(board[r][c] == ch){
                            if(!box.add(ch)){
                                return false;
                            }
                        }
                    }
                }

            }
        }
        return true;
    }
}