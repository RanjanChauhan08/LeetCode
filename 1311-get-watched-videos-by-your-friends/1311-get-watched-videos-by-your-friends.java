class Solution {
    public List<String> watchedVideosByFriends(List<List<String>> watchedVideos, int[][] friends, int id, int level) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<friends.length;i++)adj.add(new ArrayList<>());
        for(int i=0;i<friends.length;i++){
            for(int j=0;j<friends[i].length;j++){
                adj.get(i).add(friends[i][j]);
            }
        }
        Map<String,Integer>map=new HashMap<>();
        Queue<Integer>queue=new LinkedList<>();
        int[]visited=new int[friends.length];
        visited[id]=1;
        queue.add(id);
        int cur=0;
        while(!queue.isEmpty()){
            if(cur==level){
                int size=queue.size();
                for(int i=0;i<size;i++){
                    int v=queue.poll();
                    for(String str:watchedVideos.get(v)){
                        if(map.containsKey(str)){
                            int nv=map.get(str);
                            map.put(str,nv+1);
                        }
                        else{
                            map.put(str,1);
                        }
                    }
                }
                break;
            }
            cur++;
            int size=queue.size();
            for(int i=0;i<size;i++){
                int node=queue.poll();
                for(Integer newNode:adj.get(node)){
                    if(visited[newNode]==0){
                        visited[newNode]=1;
                        queue.add(newNode);
                    }
                }
            }
        }
        List<String>ans=new ArrayList<>();
        map.entrySet().stream()
            .sorted(
                Map.Entry.<String, Integer>comparingByValue()
                .thenComparing(Map.Entry.comparingByKey())
            )
            .forEach(entry -> ans.add(entry.getKey()));
        return ans;
    }
}