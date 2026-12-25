class Solution {
    public boolean helper(int[]nums,int cur,int[]visited,boolean[]notPoss){
        visited[cur]=1;
        if(cur==nums.length-1)return true;
        if(!notPoss[cur])return false;
        for(int i=nums[cur];i>0;i--){
            if(cur+i>=nums.length)continue;
            if(visited[cur+i]==1)continue;
            if(helper(nums,cur+i,visited,notPoss))return true;
            visited[i]=0;
        }
        visited[cur]=0;
        notPoss[cur]=false;
        return false;
    }
    public boolean canJump(int[] nums) {
        int[]visited=new int[nums.length];
        boolean[]notPoss=new boolean[nums.length];
        Arrays.fill(notPoss,true);
        return helper(nums,0,visited,notPoss);
    }
}