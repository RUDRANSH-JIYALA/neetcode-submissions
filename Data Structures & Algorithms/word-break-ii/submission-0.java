class Solution {
    Map<Integer, List<String>> memo = new HashMap<>();
    Set<String> dict = new HashSet<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        dict.addAll(wordDict);
        return dfs(s, 0);
    }

    private List<String> dfs(String s, int start) {

        if (start == s.length()) {
            return new ArrayList<>(Arrays.asList(""));
        }

        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();

        for (int end = start + 1; end <= s.length(); end++) {

            String word = s.substring(start, end);

            if (dict.contains(word)) {

                List<String> remaining = dfs(s, end);

                for (String suffix : remaining) {

                    if (suffix.isEmpty()) {
                        result.add(word);
                    } else {
                        result.add(word + " " + suffix);
                    }
                }
            }
        }

        memo.put(start, result);

        return result;
    }
}