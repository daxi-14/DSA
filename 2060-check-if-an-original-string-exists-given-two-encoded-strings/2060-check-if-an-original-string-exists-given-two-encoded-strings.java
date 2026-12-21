class Solution {
    private String s1, s2;
    private Set<Long> failed;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.failed = new HashSet<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Encode the state to avoid repeated calculations.
        long key = ((long) i * 41 + j) * 40001L + diff + 20000;

        if (failed.contains(key)) {
            return false;
        }

        // Option 1: Interpret 1, 2, or 3 digits in s1 as a number.
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        // Option 2: Interpret 1, 2, or 3 digits in s2 as a number.
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        // Option 3: Match characters when there is no difference.
        if (diff == 0 &&
            i < s1.length() &&
            j < s2.length() &&
            s1.charAt(i) == s2.charAt(j) &&
            !Character.isDigit(s1.charAt(i))) {

            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        // Option 4: Consume an unmatched character from s2.
        if (diff > 0 &&
            j < s2.length() &&
            !Character.isDigit(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        // Option 5: Consume an unmatched character from s1.
        if (diff < 0 &&
            i < s1.length() &&
            !Character.isDigit(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        failed.add(key);
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna