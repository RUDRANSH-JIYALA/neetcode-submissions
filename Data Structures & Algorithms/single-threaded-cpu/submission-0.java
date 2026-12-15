class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        int[][] sorted = new int[n][3];

        for (int i = 0; i < n; i++) {
            sorted[i][0] = tasks[i][0];
            sorted[i][1] = tasks[i][1];
            sorted[i][2] = i;
        }

        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        int[] result = new int[n];

        long time = 0;
        int i = 0;
        int k = 0;

        while (i < n || !pq.isEmpty()) {

            if (pq.isEmpty() && time < sorted[i][0]) {
                time = sorted[i][0];
            }

            while (i < n && sorted[i][0] <= time) {
                pq.offer(new int[]{sorted[i][1], sorted[i][2]});
                i++;
            }

            int[] task = pq.poll();

            int processingTime = task[0];
            int index = task[1];

            result[k++] = index;
            time += processingTime;
        }

        return result;
    }
}