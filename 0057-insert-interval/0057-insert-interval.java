
import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> list = new ArrayList<>();
        int i=0;
        int n=intervals.length;
        while(i<n && intervals[i][1]<newInterval[0]){
            list.add(new int[]{intervals[i][0],intervals[i][1]});
            i++;
        }
        while(i<n && intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;
        }
        list.add(new int[]{newInterval[0],newInterval[1]});
        while(i<n){
            list.add(new int[]{intervals[i][0],intervals[i][1]});
            i++;
        }
        int[][]ans=new int[list.size()][2];
        int x=0;
        while(x<list.size()){
            ans[x][0]=list.get(x)[0];
            ans[x][1]=list.get(x)[1];
            x++;
        }
        return ans;
    }
}
