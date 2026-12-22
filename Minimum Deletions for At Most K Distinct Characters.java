import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 25; i >= 0 && toRemove > 0; i--) {
            if (freq[i] > 0) {
                // Keep the `toRemove` least frequent? No—sort ascending and remove smallest frequencies!
            }
        }

        // Sort ascending: zeros come first, then smallest positive frequencies.
        int removed = 0;
        for (int count : freq) {
            if (count > 0 && removed < toRemove) {
                deletions += count;
                removed++;
            }
        }

        return deletions;
    }
}
