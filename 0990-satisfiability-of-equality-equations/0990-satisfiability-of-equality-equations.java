import java.util.*;

class DisjointSet {
    int[] parent;
    int[] rank;

    DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int findUPar(int node) {

        if (node == parent[node]) {
            return node;
        }

        return parent[node] = findUPar(parent[node]);
    }

    void unionByRank(int u, int v) {

        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if (ulp_u == ulp_v) {
            return;
        }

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
    public boolean equationsPossible(String[] equations) {
        
        DisjointSet ds = new DisjointSet(26);

        // First pass: Process all equalities
        for (String s : equations) {

            if (s.charAt(1) == '=') {

                int a = s.charAt(0) - 'a';
                int b = s.charAt(3) - 'a';

                ds.unionByRank(a, b);
            }
        }

        // Second pass: Check all inequalities
        for (String s : equations) {

            if (s.charAt(1) == '!') {

                int a = s.charAt(0) - 'a';
                int b = s.charAt(3) - 'a';

                if (ds.isConnected(a, b)) {
                    return false;
                }
            }
        }

        return true;
    }
}