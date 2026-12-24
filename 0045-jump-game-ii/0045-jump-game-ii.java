class Solution {
    public void helper(int[]nums,int cur,int steps,int[]ans,int[]memo){
        if(cur==nums.length-1){
            ans[0]=Math.min(ans[0],steps);
            return;
        }
        if(steps >= ans[0]) return;
        if(memo[cur]<=steps)return;
        else memo[cur]=steps;
        for(int i = nums[cur]; i >= 1; i--){
            if(i+cur>=nums.length)continue;
            helper(nums,cur+i,steps+1,ans,memo);
        }
    }
    public int jump(int[] nums) {
        int[]memo=new int[nums.length];
        Arrays.fill(memo,10000000);
        int[]ans={10000000};
        helper(nums,0,0,ans,memo);
        return ans[0];
    }
}