class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark intervals covered by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int additionalBulbs = 0;
        int activeBulbs = 0;
        int extraCoveredUntil = -1;

        for (int i = 0; i < n; i++) {
            activeBulbs += diff[i];

            // If position i is not covered by existing or newly added bulbs
            if (activeBulbs == 0 && i > extraCoveredUntil) {
                additionalBulbs++;
                // Place a new bulb at i + 1, covering [i, i + 2]
                extraCoveredUntil = i + 2;
            }
        }

        return additionalBulbs;
    }
}
