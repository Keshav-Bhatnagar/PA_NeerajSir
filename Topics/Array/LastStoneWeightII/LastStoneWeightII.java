class Solution {
    public int lastStoneWeightII(int[] stones) {
        int totalSum = 0;

        for (int num : stones) {
            totalSum += num;
        }

        boolean[] dp = new boolean[totalSum / 2 + 1];
        dp[0] = true;

        for (int num : stones) {
            for (int target = totalSum / 2; target >= num; target--) {
                dp[target] = dp[target] || dp[target - num];
            }
        }

        for (int s = totalSum / 2; s >= 0; s--) {
            if (dp[s]) {
                return totalSum - 2 * s;
            }
        }

        return 0;
    }
}