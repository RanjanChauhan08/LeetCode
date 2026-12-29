class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer>arr=new ArrayList<>();
        for(Integer i:nums)arr.add(i);
        for(int i=0;i<arr.size()-2;i++){
            if(arr.get(i).equals(arr.get(i+2))){
                arr.remove(i);
                i--;
            }
        }
        int x=0;
        for(Integer i:arr){
            nums[x++]=i;
        }
        return x;
    }
}