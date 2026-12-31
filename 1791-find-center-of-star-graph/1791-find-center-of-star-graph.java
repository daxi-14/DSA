class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length+1;

        int[] freq = new int[n+1];
        for (int i=0;i<n-1;i++) {
            int x = edges[i][0];
            int y = edges[i][1];
            freq[x]++;
            freq[y]++;

            if (freq[x] > 1) return x;
            if (freq[y] > 1) return y;
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna