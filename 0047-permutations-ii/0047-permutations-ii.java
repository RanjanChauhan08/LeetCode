import java.util.*;
class Solution {
     public void helper(Set<List<Integer>>temp,List<Integer>ls,int size,int[]nums,int[]visited,int ind){
        visited[ind]=1;
        if(size==nums.length-1){
            ls.add(nums[ind]);
            ArrayList<Integer>t=new ArrayList<>(ls);
            temp.add(t);
            visited[ind]=0;
            ls.remove(ls.size()-1);
            return;
        }
        ls.add(nums[ind]);
        for(int i=0;i<nums.length;i++){
            if(visited[i]==1)continue;
            helper(temp,ls,size+1,nums,visited,i);
        }
        visited[ind]=0;
        ls.remove(ls.size()-1);
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>>temp=new HashSet<>();
        List<Integer>ls=new ArrayList<>();
        int[]visited=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            helper(temp,ls,0,nums,visited,i);
            visited[i]=0;
        }
        List<List<Integer>>ans=new ArrayList<>();
        for(List<Integer>l:temp){
            ans.add(l);
        }
        return ans;
    }
}