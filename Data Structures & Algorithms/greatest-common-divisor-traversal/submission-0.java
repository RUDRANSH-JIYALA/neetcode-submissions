class Solution {

    int[] parent;
    int[] size;

    public boolean canTraverseAllPairs(int[] nums) {

        int n = nums.length;

        if (n == 1) return true;

        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }

        for (int num : nums) {
            if (num == 1) return false;
        }

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[] spf = new int[max + 1];

        for (int i = 2; i <= max; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= max; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }

        int[] primeOwner = new int[max + 1];
        java.util.Arrays.fill(primeOwner, -1);

        for (int i = 0; i < n; i++) {

            int num = nums[i];

            while (num > 1) {

                int prime = spf[num];

                if (primeOwner[prime] == -1) {
                    primeOwner[prime] = i;
                } else {
                    union(i, primeOwner[prime]);
                }

                while (num % prime == 0) {
                    num /= prime;
                }
            }
        }

        int root = find(0);

        for (int i = 1; i < n; i++) {
            if (find(i) != root) {
                return false;
            }
        }

        return true;
    }

    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) return;

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }
}