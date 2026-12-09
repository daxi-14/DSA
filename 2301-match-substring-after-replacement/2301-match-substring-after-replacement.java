class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        int m = s.length();
        int n = sub.length();

        for (int i = 0; i <= m - n; i++) {
            boolean match = true;

            for (int j = 0; j < n; j++) {
                char sc = s.charAt(i + j);
                char subc = sub.charAt(j);

                if (sc != subc && !canReplace[subc][sc]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna