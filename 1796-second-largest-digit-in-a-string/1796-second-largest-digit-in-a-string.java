class Solution {
    public int secondHighest(String s) {
        boolean[] freq = new boolean[10];
        for (int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int num = c - '0';
                freq[num] = true;
            }
        }

        boolean highest = false;
        for (int i=9;i>=0;i--) {
            if (freq[i] && !highest) { 
                highest = true;
                continue;
            }
            if (freq[i] && highest) return i;
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna