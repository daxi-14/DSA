
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int count : freq) {
            if (count > 0) {
                pq.offer(count);
            }
        }

        int deletions = 0;

        while (pq.size() > k) {
            deletions += pq.poll();
        }

        return deletions;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna