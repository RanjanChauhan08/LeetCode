class Solution {
    public int[] loudAndRich(int[][] richer, int[] quiet) {
        int[]ans=new int[quiet.length];
        for(int i=0;i<ans.length;i++)ans[i]=-1;
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<ans.length;i++)adj.add(new ArrayList<>());
        for(int i=0;i<richer.length;i++){
            int a=richer[i][0];
            int b=richer[i][1];
            adj.get(b).add(a);
        }
        for(int i=0;i<ans.length;i++){
            Queue<Integer>queue=new LinkedList<>();
            int[]visited=new int[ans.length];
            queue.add(i);
            Set<Integer>set=new HashSet<>();
            int val=quiet[i];
            int miniAns=i;
            while(!queue.isEmpty()){
                int node=queue.poll();
                visited[node]=1;
                set.add(node);
                for(Integer newNode:adj.get(node)){
                    if(visited[newNode]==1)continue;
                    int candidate=ans[newNode];
                    if(ans[newNode]!=-1){
                        if(val>quiet[candidate]){
                            val=quiet[candidate];
                            miniAns=candidate;
                        }
                        continue;
                    }
                    queue.add(newNode);
                }
            }
            for(Integer j:set){
                if(val>quiet[j]){
                    val=quiet[j];
                    miniAns=j;
                }
            }
            ans[i]=miniAns;
        }
        return ans;
    }
}