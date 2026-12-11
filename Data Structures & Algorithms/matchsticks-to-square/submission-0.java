class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for (int x : matchsticks) {
            sum += x;
        }

        if (sum % 4 != 0) return false;

        int side = sum / 4;

        java.util.Arrays.sort(matchsticks);

        int n = matchsticks.length;

        if (matchsticks[n - 1] > side) return false;

        int[] sides = new int[4];

        return dfs(matchsticks, n - 1, sides, side);
    }

    private boolean dfs(int[] arr, int index, int[] sides, int target) {
        if (index < 0) {
            return true;
        }

        int curr = arr[index];

        for (int i = 0; i < 4; i++) {
            if (sides[i] + curr <= target) {
                sides[i] += curr;

                if (dfs(arr, index - 1, sides, target)) {
                    return true;
                }

                sides[i] -= curr;
            }

            if (sides[i] == 0) break;
        }

        return false;
    }
}