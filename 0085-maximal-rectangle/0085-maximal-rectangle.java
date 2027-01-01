class Solution {
    public int maximalRectangle(char[][] matrix) {
        int[][]mat=new int[matrix.length][matrix[0].length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(i==0){
                    mat[i][j]=matrix[i][j]-'0';
                }
                else{
                    if(matrix[i][j]-'0'==1){
                        mat[i][j]=mat[i-1][j]+1;
                    }
                    else{
                        mat[i][j]=0;
                    }
                }
            }
        }
        int ans=0;
        for(int i=0;i<mat.length;i++){
            Stack<Integer>st=new Stack<>();
            for(int j=0;j<=mat[i].length;j++){
                int curr = (j == mat[i].length) ? 0 : mat[i][j];
                while(!st.isEmpty() && mat[i][st.peek()] >= curr){
                    int ind = st.pop();
                    int width;
                    if(st.isEmpty()) {
                        width=j;
                    }
                    else{
                        width=j-st.peek()-1;
                    }
                    int val=mat[i][ind]*width;
                    ans=Math.max(ans, val);
                }
                st.push(j);
            }
        }
        return ans;
    }
}