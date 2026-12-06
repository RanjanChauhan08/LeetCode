class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        Set<Integer>set=new HashSet<>();
        for(int i=0;i<n;i++)set.add(i);
        for(int i=0;i<n;i++)adj.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            int l=leftChild[i];
            int r=rightChild[i];
            if(l!=-1){
                adj.get(i).add(l);
                if(set.contains(l))set.remove(l);
            }
            if(r!=-1){
                adj.get(i).add(r);
                if(set.contains(r))set.remove(r);
            }
        }
        if(set.isEmpty() || set.size()>1)return false;
        Queue<Integer>queue=new LinkedList<>();
        int f=set.iterator().next();
        queue.add(f);
        int[]visited=new int[n];
        visited[f]=1;
        while(!queue.isEmpty()){
            int node=queue.poll();
            for(Integer newNode:adj.get(node)){
                if(visited[newNode]==1)return false;
                queue.add(newNode);
                visited[newNode]=1;
            }
        }
        for(int i=0;i<n;i++){
            if(visited[i]==0)return false;
        }
        return true;
    }
}