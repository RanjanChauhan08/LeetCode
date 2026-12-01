class Solution {
    public void dfs(ArrayList<ArrayList<Integer>>adj,List<List<Integer>>ans,List<Integer>miniAns,int node){
        if(node==adj.size()-1){
            miniAns.add(node);
            List<Integer>temp=new ArrayList<>(miniAns);
            ans.add(temp);
            return;
        }
        miniAns.add(node);
        for(Integer newNode:adj.get(node)){
            dfs(adj,ans,miniAns,newNode);
            miniAns.remove(miniAns.size()-1);
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>>ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<graph.length;i++)adj.add(new ArrayList<>());
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                adj.get(i).add(graph[i][j]);
            }
        }
        List<Integer>miniAns=new ArrayList<>();
        dfs(adj,ans,miniAns,0);
        return ans;
    }
}