class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int i = 0, j = 0;

        for (int k = 0; k < n; k++) {
            char ch = t.charAt(k);

            if (s.charAt(i) == ch) {
                i++;
            }

            i = Math.max(i, j + 1);

            if (s.charAt(j) == ch) {
                j++;
            }

            if (i == m || j == m) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna