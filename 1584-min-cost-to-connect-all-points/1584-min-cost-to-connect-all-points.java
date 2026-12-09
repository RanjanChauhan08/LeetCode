
class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[0] = 0;

        int ans = 0;

        for(int i = 0; i < n; i++) {

            int min = Integer.MAX_VALUE;
            int node = -1;

            // Find minimum distance unvisited node
            for(int j = 0; j < n; j++) {

                if(!visited[j] && dist[j] < min) {
                    min = dist[j];
                    node = j;
                }
            }

            visited[node] = true;
            ans += min;

            // Update distances
            for(int j = 0; j < n; j++) {

                if(!visited[j]) {

                    int cost = Math.abs(points[node][0] - points[j][0])
                             + Math.abs(points[node][1] - points[j][1]);

                    dist[j] = Math.min(dist[j], cost);
                }
            }
        }

        return ans;
    }
}
