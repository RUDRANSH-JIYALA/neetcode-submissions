class Solution {

    int[] parent;
    int[] rank;

    void init(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    boolean union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) {
            return false;
        }

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }

        return true;
    }

    int kruskal(int n, int[][] edges, int skip, int force) {

        init(n);

        int cost = 0;
        int count = 0;

        if (force != -1) {
            int[] e = edges[force];

            union(e[0], e[1]);
            cost += e[2];
            count++;
        }

        for (int i = 0; i < edges.length; i++) {

            if (i == skip || i == force) {
                continue;
            }

            int[] e = edges[i];

            if (union(e[0], e[1])) {
                cost += e[2];
                count++;
            }
        }

        return count == n - 1 ? cost : Integer.MAX_VALUE;
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
            int n, int[][] edges) {

        int m = edges.length;

        int[][] sorted = new int[m][4];

        for (int i = 0; i < m; i++) {
            sorted[i] = new int[]{
                edges[i][0],
                edges[i][1],
                edges[i][2],
                i
            };
        }

        Arrays.sort(sorted, (a, b) ->
            Integer.compare(a[2], b[2])
        );

        int[][] original = new int[m][3];

        for (int i = 0; i < m; i++) {
            original[i] = sorted[i];
        }

        int baseCost = kruskal(n, original, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            int without = kruskal(n, original, i, -1);

            if (without > baseCost) {
                critical.add(original[i][3]);
            } else {

                int with = kruskal(n, original, -1, i);

                if (with == baseCost) {
                    pseudo.add(original[i][3]);
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        result.add(critical);
        result.add(pseudo);

        return result;
    }
}