class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n];
        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        // f[i]: Longest arithmetic subarray ending at i
        // g[i]: Longest arithmetic subarray starting at i
        int[] f = new int[n];
        int[] g = new int[n];

        Arrays.fill(f, 2);
        Arrays.fill(g, 2);

        f[0] = 1;
        g[n - 1] = 1;

        // Build prefix lengths
        for (int i = 2; i < n; i++) {
            if (diff[i] == diff[i - 1]) {
                f[i] = f[i - 1] + 1;
            }
        }

        // Build suffix lengths
        for (int i = n - 3; i >= 0; i--) {
            if (diff[i + 1] == diff[i + 2]) {
                g[i] = g[i + 1] + 1;
            }
        }

        int ans = 3;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(f[i], g[i]));

            // Extend an arithmetic subarray from the left
            if (i > 0) {
                ans = Math.max(ans, f[i - 1] + 1);
            }

            // Extend an arithmetic subarray from the right
            if (i + 1 < n) {
                ans = Math.max(ans, g[i + 1] + 1);
            }

            // Replace nums[i] to connect both sides
            if (i > 0 && i < n - 1) {
                int d = nums[i + 1] - nums[i - 1];

                if (d % 2 == 0) {
                    d /= 2;

                    int len = 3;

                    if (i > 1 && d == diff[i - 1]) {
                        len += f[i - 1] - 1;
                    }

                    if (i < n - 2 && d == diff[i + 2]) {
                        len += g[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna