class Solution {
    public boolean checkIf(char[][]board,String word,int[][]visited,int x,int y,int pos){
        visited[x][y]=1;
        if(pos==word.length()-1 && word.charAt(pos)==board[x][y])return true;
        int[]dx={0,1,0,-1};
        int[]dy={-1,0,1,0};
        for(int i=0;i<4;i++){
            int da=dx[i]+x;
            int db=dy[i]+y;
            if(da<0 || da>=board.length || db<0 || db>=board[0].length)continue;
            if(visited[da][db]==1)continue;
            if(board[da][db]==word.charAt(pos+1)){
                if(checkIf(board,word,visited,da,db,pos+1))return true;
            }
        }
        visited[x][y]=0;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        char st=word.charAt(0);
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                char ch=board[i][j];
                if(ch==st){
                    int[][]visited=new int[board.length][board[0].length];
                    if(checkIf(board,word,visited,i,j,0))return true;
                }
            }
        }
        return false;
    }
}