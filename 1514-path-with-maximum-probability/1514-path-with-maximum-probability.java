class Solution {

    public double maxProbability(int n, int[][] edges,
                                 double[] succProb,
                                 int start_node, int end_node) {

        ArrayList<ArrayList<double[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int a = edges[i][0];
            int b = edges[i][1];

            adj.get(a).add(new double[]{b, succProb[i]});
            adj.get(b).add(new double[]{a, succProb[i]});
        }

        double[] prob = new double[n];

        prob[start_node] = 1.0;

        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[1], a[1])
        );

        pq.add(new double[]{start_node, 1.0});

        while (!pq.isEmpty()) {

            double[] curr = pq.poll();

            int node = (int) curr[0];
            double probability = curr[1];

            if (node == end_node) {
                return probability;
            }

            if (probability < prob[node]) continue;
            
            prob[node]=probability;

            for (double[] next : adj.get(node)) {

                int newNode = (int) next[0];

                double newProb = probability * next[1];

                if (newProb > prob[newNode]) {

                    prob[newNode] = newProb;

                    pq.add(new double[]{newNode, newProb});
                }
            }
        }

        return 0.0;
    }
}