class DisjointSet{
    int[]parent;
    int[]rank;
    DisjointSet(int n){
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=0;
        }
    }
    int findUPar(int node){
        if(node==parent[node])return node;
        return parent[node]=findUPar(parent[node]);
    }
    void unionByRank(int u,int v){
        int ulp_u=findUPar(u);
        int ulp_v=findUPar(v);
        if (rank[ulp_u] < rank[ulp_v]) {
            parent[ulp_u] = ulp_v;
        }
        else if (rank[ulp_v] < rank[ulp_u]) {
            parent[ulp_v] = ulp_u;
        }
        else {
            parent[ulp_v] = ulp_u;
            rank[ulp_u]++;
        }
    }
    boolean isConnected(int u, int v) {
        return findUPar(u) == findUPar(v);
    }
}
class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        DisjointSet ds=new DisjointSet(n+1);
        int[]enemy=new int[n+1];
        for(int i=0;i<dislikes.length;i++){
            int a=dislikes[i][0];
            int b=dislikes[i][1];
            if(ds.isConnected(a,b))return false;
            if(enemy[a]==0){
                enemy[a]=b;
            }
            else{
                ds.unionByRank(enemy[a],b);
            }
            if(enemy[b]==0){
                enemy[b]=a;
            }
            else{
                ds.unionByRank(enemy[b],a);
            }
        }
        return true;
    }
}