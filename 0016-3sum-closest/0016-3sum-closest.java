class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int ans=-1;
        int sum=100000000;
        for(int i=0;i<nums.length-2;i++){
            int a=nums[i];
            int j=i+1;
            int k=nums.length-1;
            while(j<k && j<nums.length && k>0){
                int cur=a+nums[j]+nums[k];
                if(Math.abs(target-cur)<sum){
                    ans=cur;
                    if(cur==target)return target;
                    sum=Math.abs(target-cur);
                }
                if(cur>target){
                    k=k-1;
                }
                else{
                    j=j+1;
                }
            }
        }
        return ans;
    }
}