class Solution {
    public int maxArea(int[] height) {
        int low=0;
        int high=height.length-1;
        int ans=Integer.MIN_VALUE;
        while(low<high){
            int width=high-low;
            int hight=Math.min(height[low],height[high]);
            ans=Math.max(ans,width*hight);
            if(height[low]>height[high]){
                high--;
            }
            else{
                low++;
            }
        }
        return ans;
    }
}