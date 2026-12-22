class Solution {
    public boolean helper(char[][]board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    char ch=board[i][j];
                    if(!validChar(board,i,j,ch))return false;
                }
            }
        }
        return true;
    }
     public boolean validChar(char[][] board, int x, int y, char ch) {

        int nx = (x / 3) * 3;
        int ny = (y / 3) * 3;

        for(int i = 0; i < 9; i++) {

            // Row
            if(i != y && board[x][i] == ch)
                return false;

            // Column
            if(i != x && board[i][y] == ch)
                return false;
        }

        // 3x3 box
        for(int i = nx; i < nx + 3; i++) {
            for(int j = ny; j < ny + 3; j++) {

                if((i != x || j != y) && board[i][j] == ch)
                    return false;
            }
        }

        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        return helper(board);
    }
}