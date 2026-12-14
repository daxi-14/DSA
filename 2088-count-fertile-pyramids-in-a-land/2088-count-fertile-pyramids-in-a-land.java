
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        // Downward pyramids
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i + 1 < m && j > 0 && j < n - 1) {
                        dp[i][j] += Math.min(
                            dp[i + 1][j],
                            Math.min(dp[i + 1][j - 1],
                                     dp[i + 1][j + 1])
                        );
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        // Upward pyramids
        dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i > 0 && j > 0 && j < n - 1) {
                        dp[i][j] += Math.min(
                            dp[i - 1][j],
                            Math.min(dp[i - 1][j - 1],
                                     dp[i - 1][j + 1])
                        );
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna