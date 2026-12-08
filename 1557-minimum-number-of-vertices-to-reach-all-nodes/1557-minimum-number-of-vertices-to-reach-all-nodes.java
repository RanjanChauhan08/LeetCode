class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        Set<Integer>set=new HashSet<>();
        Queue<Integer>queue=new LinkedList<>();
        int[]visited=new int[n];
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++)adj.add(new ArrayList<>());
        for(List<Integer>ls:edges){
            adj.get(ls.get(0)).add(ls.get(1));
        }
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                queue.add(i);
                while(!queue.isEmpty()){
                    int node=queue.poll();
                    if(visited[node]==0){
                        set.add(node);
                    }
                    visited[node]=1;
                    for(Integer newNode:adj.get(node)){
                        if(set.contains(newNode)){
                            set.remove(newNode);
                            continue;
                        }
                        if(visited[newNode]==1)continue;
                        queue.add(newNode);
                        visited[newNode]=1;
                    }
                }
            }
        }
        List<Integer>ans=new ArrayList<>();
        for(Integer i:set){
            ans.add(i);
        }
        return ans;
    }
}