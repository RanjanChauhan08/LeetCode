class Solution {
    public int lowerBound(int[] nums, int target) {

    int low = 0;
    int high = nums.length;

    while(low < high) {

        int mid = low + (high - low) / 2;

        if(nums[mid] >= target) {
            high = mid;
        }
        else {
            low = mid + 1;
        }
    }

    return low;
}
    public int upperBound(int[] nums, int target) {

    int low = 0;
    int high = nums.length;

    while(low < high) {

        int mid = low + (high - low) / 2;

        if(nums[mid] > target) {
            high = mid;
        }
        else {
            low = mid + 1;
        }
    }

    return low;
}
    public int[] searchRange(int[] nums, int target) {
        int[]ans={-1,-1};
        int n=nums.length;
        int lb=lowerBound(nums,target);
        int hb=upperBound(nums,target);
        if(lb>=0 && lb<n && nums[lb]==target){
            return new int[]{lb,hb-1};
        }
        return ans;
    }
}