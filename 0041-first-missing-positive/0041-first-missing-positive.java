class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int num=nums[i];
            if(num<=0 || num>n){
                nums[i]=100000000;
            }
        }
        for(int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]) - 1;
            if(num < n && num >= 0) {
                if(nums[num]<0)continue;
                nums[num] = -(nums[num]);
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]>0)return i+1;
        }
        return n+1;
    }
}