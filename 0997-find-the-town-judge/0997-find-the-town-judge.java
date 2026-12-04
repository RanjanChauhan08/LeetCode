class Solution {
    public int findJudge(int n, int[][] trust) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n+1;i++)adj.add(new ArrayList<>());
        for(int i=0;i<trust.length;i++){
            int a=trust[i][0];
            int b=trust[i][1];
            adj.get(a).add(b);
        }
        int judge=-1;
        for(int i=1;i<n+1;i++){
            if(adj.get(i).isEmpty()){
                judge=i;
                break;
            }
        }
        if(judge==-1)return -1;
        for(int i=1;i<n+1;i++){
            if(judge==i)continue;
            boolean bt=false;
            for(Integer j:adj.get(i)){
                if(j==judge)bt=true;
            }
            if(!bt)return -1;
        }
        return judge;
    }
}