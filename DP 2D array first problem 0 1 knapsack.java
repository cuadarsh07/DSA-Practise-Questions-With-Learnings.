import java.util.Arrays;

class Solution {

    static int solve(int[] weight, int[] value,
                     int index, int capacity, int[][] dp) {

        // Base case: only one item remaining
        if (index == 0) {
            if (weight[0] <= capacity) {
                return value[0];
            }
            return 0;
        }

        // Already solved this subproblem
        if (dp[index][capacity] != -1) {
            return dp[index][capacity];
        }

        // Exclude the current item
        int exclude = solve(weight, value,
                            index - 1, capacity, dp);

        // Include the current item
        int include = 0;

        if (weight[index] <= capacity) {  //condition check weight avaiable in oir capacity or not before picking
            include = value[index] +
                      solve(weight, value, index - 1,
                            capacity - weight[index], dp);    //in function call, see 2 thingschanging , index as usual, capacity also ,so 2d dp problem.
        }

        // Store and return the maximum
        return dp[index][capacity] = Math.max(include, exclude);
    }

    static int knapsack(int[] weight, int[] value,
                        int n, int capacity) {

        int[][] dp = new int[n][capacity + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(weight, value, n - 1, capacity, dp);
    }
}




Pattern: 2D DP — 0/1 Knapsack ("Take or Skip" Each Item Once),when we have to try all possible ways and fulfila  capacity or we have a limit to reach. 

How to spot it:
1. High-Level Intuition (The Mental Picture)
Imagine standing in front of a row of N boxes (index 0 to N - 1). You have a quota to fulfill or a limit you cannot cross. You must walk past each box once, and at each box you only have two buttons:

Press TAKE: You pay/gain this box's score, and your remaining quota/limit changes by this box's weight/power. Then you step to the next box (idx + 1).

Press SKIP: Nothing changes in your score or quota. You just step to the next box (idx + 1).

Whenever a problem gives you a list of single-use items and a single resource/target constraint where every item is a Take vs. Skip decision, it is 0/1 Knapsack.





  . The Two Flavors of 0/1 Knapsack (Watch the Base Cases!)
0/1 Knapsack problems come in two directions depending on the constraint:

"Stay Within Limit" (Capacity W going down to 0 — e.g., Classic Knapsack, Partition Equal Subset Sum):

You cannot go below 0 (if (weight[idx] > cap) only skip).

Base case when idx == n: return 0 (valid, you stayed within limit).

"Meet or Exceed Target" (Requirement rem going down to <= 0 — e.g., Painting the Walls):

Going below 0 is allowed and good (you covered more walls than needed!).

Base case if (rem <= 0) return 0; comes first (goal achieved, no more cost needed).

Base case if (idx == n) return INF; comes second (ran out of items while rem > 0, so this path failed).




  Intuition & Approach (Painting the Walls - LC 2742):
- Core Idea: At index `idx` with `rem` walls still needing to be painted:
  * Base case 1: `rem <= 0` -> All walls covered! Return `0` extra cost.
  * Base case 2: `idx == n` -> No walls left to consider, but `rem > 0` -> Impossible; return a large sentinel (`1e9` / `Integer.MAX_VALUE / 2` to avoid overflow when adding `cost[idx]`).
  * Choice 1 (Paid painter takes wall `idx`): Pays `cost[idx]`, takes `time[idx]` time (free painter can paint `time[idx]` walls during this time), plus wall `idx` itself is painted -> `1 + time[idx]` walls covered in total.
    Transition: `cost[idx] + solve(idx + 1, rem - (1 + time[idx]))`
  * Choice 2 (Skip wall `idx` for free painter): No direct cost paid here; move to next wall with same `rem`.
    Transition: `solve(idx + 1, rem)`
  * Take `min` of both choices and memoize in `dp[idx][rem]`.

Complexity:
- Time:  O(N^2) — At most `N` indices and `N` remaining walls needed (clamping `rem` to `0` if negative keeps states within `0..N`).
- Space: O(N^2) — `dp[N][N + 1]` table plus `O(N)` recursion stack.




  code : with memoization : 

leetcode : 2742


import java.util.*;  

class Solution {
    public int paintWalls(int[] cost, int[] time) {

        int n = cost.length;

        int[][] dp = new int[n+1][n+1];

        for (int[] row : dp) {   //note becasuse of 2d array note this. 
          Arrays.fill(row, -1);
        }

        
        int ans = SolveMem(cost, time,0,n,dp);

        return ans;


    }

    private int SolveMem(int[] cost, int[] time, int index, int rem, int[][] dp) {

        int n = cost.length;

        if (rem <= 0) return 0;      // Saari walls cover ho gayi (chahe idx == n ho gaya ho)
        if (index == n) return (int) 1e9; // Walls khatam, par rem abhi bhi > 0 hai -> impossible

        if(dp[index][rem] != -1) return dp[index][rem];

        int take = cost[index] + SolveMem(cost, time, index + 1, rem - 1 - time[index], dp);

        int skip = SolveMem(cost, time, index + 1, rem, dp);

        dp[index][rem] = Math.min(take, skip);

        return dp[index][rem];


    }
}
