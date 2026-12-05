
class Solution {
    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries) {

        boolean[][] pre = new boolean[numCourses][numCourses];

        // Step 1: Direct prerequisites
        for(int[] p : prerequisites){
            pre[p[0]][p[1]] = true;
        }

        // Step 2: Find indirect prerequisites
        for(int k = 0; k < numCourses; k++){
            for(int i = 0; i < numCourses; i++){
                for(int j = 0; j < numCourses; j++){

                    if(pre[i][k] && pre[k][j]){
                        pre[i][j] = true;
                    }
                }
            }
        }

        // Step 3: Answer queries
        List<Boolean> ans = new ArrayList<>();

        for(int[] q : queries){
            ans.add(pre[q[0]][q[1]]);
        }

        return ans;
    }
}
