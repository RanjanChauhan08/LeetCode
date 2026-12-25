
import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        ArrayList<int[]> list = new ArrayList<>();

        int start = newInterval[0];
        int end = newInterval[1];

        for(int i = 0; i < intervals.length; i++) {

            int s = intervals[i][0];
            int e = intervals[i][1];

            if(e < start) {
                int[] newLs = {s,e};
                list.add(newLs);
                continue;
            }

            else if(s > end) {
                int[] newLs = {start,end};
                list.add(newLs);

                helper(list,i,intervals);
                break;
            }

           else if(start >= s && end <= e) {
                int[] newLs = {s,e};
                list.add(newLs);

                helper(list, i+1, intervals);
                break;
            }

            else {
                int ns = Math.min(s, start);

                while(i < intervals.length && intervals[i][0] <= end) {
                    end = Math.max(end, intervals[i][1]);
                    i++;
                }

                int[] newLs = {ns, end};
                list.add(newLs);

                helper(list, i, intervals);
                break;
            }
        }

        if(intervals.length > 0 &&
           intervals[intervals.length-1][1] < start) {
            list.add(new int[]{start,end});
        }

        if(list.size() == 0) {
            return new int[][]{{start,end}};
        }

        int[][] ans = new int[list.size()][2];

        int x = 0;

        for(int[] temp : list) {
            ans[x][0] = temp[0];
            ans[x][1] = temp[1];
            x++;
        }

        return ans;
    }

    public void helper(ArrayList<int[]> list, int i, int[][] intervals) {

        for(int j = i; j < intervals.length; j++) {
            int s = intervals[j][0];
            int e = intervals[j][1];

            int[] ls = {s,e};
            list.add(ls);
        }
    }
}
