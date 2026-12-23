class Solution {
    public int openLock(String[] deadends, String target) {

        Set<String> dead = new HashSet<>(Arrays.asList(deadends));
        Set<String> visited = new HashSet<>();

        Queue<String> queue = new LinkedList<>();

        if (dead.contains("0000")) {
            return -1;
        }

        queue.offer("0000");
        visited.add("0000");

        int turns = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String current = queue.poll();

                if (current.equals(target)) {
                    return turns;
                }

                char[] arr = current.toCharArray();

                for (int j = 0; j < 4; j++) {

                    char original = arr[j];

                    // Rotate forward
                    arr[j] = (char) ((original - '0' + 1) % 10 + '0');

                    String next = new String(arr);

                    if (!dead.contains(next) && !visited.contains(next)) {
                        queue.offer(next);
                        visited.add(next);
                    }

                    // Rotate backward
                    arr[j] = (char) ((original - '0' + 9) % 10 + '0');

                    next = new String(arr);

                    if (!dead.contains(next) && !visited.contains(next)) {
                        queue.offer(next);
                        visited.add(next);
                    }

                    arr[j] = original;
                }
            }

            turns++;
        }

        return -1;
    }
}