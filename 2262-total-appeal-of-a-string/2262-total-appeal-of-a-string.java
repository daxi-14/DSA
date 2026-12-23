
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long ans = 0;
        long currentAppeal = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            currentAppeal += i - lastSeen[c];
            lastSeen[c] = i;

            ans += currentAppeal;
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna