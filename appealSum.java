import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long totalAppeal = 0;
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            // Substrings where s[i] is the FIRST occurrence of character c:
            // - Start index can be from (lastPos[c] + 1) to i  -> (i - lastPos[c]) choices
            // - End index can be from i to (n - 1)             -> (n - i) choices
            totalAppeal += (long) (i - lastPos[c]) * (n - i);
            lastPos[c] = i;
        }

        return totalAppeal;
    }
}
