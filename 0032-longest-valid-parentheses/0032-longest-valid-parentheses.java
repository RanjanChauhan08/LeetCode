class Solution {
    public int longestValidParentheses(String s) {
        int ans=0;
        int open=0;
        int close=0;
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i);
            if(ch==')'){
                close++;
                if(close==open){
                    ans=Math.max(ans,close+open);
                }
                else if(close>open){
                    close=0;
                    open=0;
                }
            }
            else if(ch=='('){
                open++;
                if(close==open){
                    ans=Math.max(ans,close+open);
                }
            }
            i++;
        }
        i=s.length()-1;
        open=0;
        close=0;
        while(i>=0){
            char ch=s.charAt(i);
            if(ch==')'){
                close++;
                if(close==open){
                    ans=Math.max(ans,close+open);
                }
            }
            else if(ch=='('){
                open++;
                if(close==open){
                    ans=Math.max(ans,close+open);
                }
                else if(open>close){
                    close=0;
                    open=0;
                }
            }
            i--;
        }
        return ans;
    }
}