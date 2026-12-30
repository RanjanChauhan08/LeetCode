class Solution {
    public boolean isValid(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else{
                char ch1=st.peek();
                char ch2=s.charAt(i);
                if(ch1=='(' && ch2==')')st.pop();
                else if(ch1=='{' && ch2=='}')st.pop();
                else if(ch1=='[' && ch2==']')st.pop();
                else st.push(ch2);
            }
        }
        return st.isEmpty();
    }
}