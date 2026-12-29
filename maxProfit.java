import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // need[i] stores the bitmask of all prerequisites for node i
        int[] need = new int[n];
        for (int[] edge : edges) {
            need[edge[1]] |= (1 << edge[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        int fullMask = totalMasks - 1;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue; // Unreachable state

            int pos = Integer.bitCount(mask) + 1;
            int available = fullMask ^ mask; // Unprocessed nodes

            while (available != 0) {
                int bit = available & -available;
                int i = Integer.numberOfTrailingZeros(bit);
                available ^= bit;

                // Check if all prerequisites for node i are already in mask
                if ((mask & need[i]) == need[i]) {
                    int nextMask = mask | bit;
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[i]);
                }
            }
        }

        return dp[fullMask];
    }
}
