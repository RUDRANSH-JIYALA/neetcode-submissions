class Solution {

    public int[] topoSort(int k, int[][] conditions) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= k; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[k + 1];

        for (int[] edge : conditions) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 1; i <= k; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        int[] order = new int[k];
        int index = 0;

        while (!q.isEmpty()) {

            int node = q.poll();

            order[index++] = node;

            for (int neighbor : adj.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.offer(neighbor);
                }
            }
        }

        if (index != k) {
            return new int[0];
        }

        return order;
    }

    public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {

        int[] rowOrder = topoSort(k, rowConditions);
        int[] colOrder = topoSort(k, colConditions);

        if (rowOrder.length == 0 || colOrder.length == 0) {
            return new int[0][0];
        }

        int[] rowPosition = new int[k + 1];
        int[] colPosition = new int[k + 1];

        for (int i = 0; i < k; i++) {
            rowPosition[rowOrder[i]] = i;
            colPosition[colOrder[i]] = i;
        }

        int[][] matrix = new int[k][k];

        for (int num = 1; num <= k; num++) {
            matrix[rowPosition[num]][colPosition[num]] = num;
        }

        return matrix;
    }
}