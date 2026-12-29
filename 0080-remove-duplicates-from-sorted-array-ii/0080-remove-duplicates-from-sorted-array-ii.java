class Solution {
    public int removeDuplicates(int[] nums) {
        int left=0;
        int right=0;
        while(right<=nums.length-1){
            int count=0;
            int n=nums[right];
            while(right<nums.length && nums[right]==n){
                count++;
                right++;
            }
            for(int i=0;i<Math.min(2,count);i++){
                nums[left]=n;
                left++;
            }
        }
        return left;
    }
}