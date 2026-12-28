class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage intervals of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int added = 0;
        int coveredUntil = -1;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Already illuminated by an existing or additional bulb
            if (active > 0 || i <= coveredUntil) {
                continue;
            }

            // Install a bulb as far right as possible
            int position = Math.min(i + 1, n - 1);

            added++;
            coveredUntil = position + 1;
        }

        return added;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna