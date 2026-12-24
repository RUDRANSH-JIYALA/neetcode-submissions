class Solution {
    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {
        boolean[][] isPrerequisite =
            new boolean[numCourses][numCourses];

        for (int[] pre : prerequisites) {
            isPrerequisite[pre[0]][pre[1]] = true;
        }

        for (int k = 0; k < numCourses; k++) {
            for (int i = 0; i < numCourses; i++) {
                for (int j = 0; j < numCourses; j++) {

                    if (isPrerequisite[i][k] &&
                        isPrerequisite[k][j]) {

                        isPrerequisite[i][j] = true;
                    }
                }
            }
        }

        List<Boolean> answer = new ArrayList<>();

        for (int[] query : queries) {
            answer.add(
                isPrerequisite[query[0]][query[1]]
            );
        }

        return answer;
    }
}