class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') {
                continue;
            }

            // Already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Prefer placing a bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }
            // Otherwise, place it on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }
            // No available position
            else {
                return -1;
            }
        }

        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna