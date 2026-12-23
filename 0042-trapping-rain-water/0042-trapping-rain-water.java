class Solution {
    public int trap(int[] height) {
        int n=height.length-1;
        int total=0;
        int rm=0;
        int lm=0;
        int l=0;
        int r=n;
        while(l<r){
            if(height[l]<=height[r]){
                if(lm>=height[l]){
                    total=total+(lm-height[l]);
                }
                else{
                    lm=height[l];
                }
                l++;
            }
            else{
                if(rm>=height[r]){
                    total=total+(rm-height[r]);
                }
                else{
                    rm=height[r];
                }
                r--;
            }
        }
        return total;
    }
}