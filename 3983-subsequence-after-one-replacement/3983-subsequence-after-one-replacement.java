class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        // prefix[i] = position in t after matching s[0...i-1]
        int[] prefix = new int[n + 1];
        prefix[0] = 0;

        for (int i = 0; i < n; i++) {
            int j = prefix[i];

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            prefix[i + 1] = (j == m) ? m + 1 : j + 1;
        }

        // suffix[i] = position in t where s[i...n-1]
        // starts when matched greedily from right
        int[] suffix = new int[n + 1];
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int j = suffix[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            suffix[i] = j;
        }

        // Already a subsequence
        if (prefix[n] <= m) return true;

        // Try replacing each character of s
        for (int i = 0; i < n; i++) {
            if (prefix[i] <= m &&
                suffix[i + 1] >= 0 &&
                prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna