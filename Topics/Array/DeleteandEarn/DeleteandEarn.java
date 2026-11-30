class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;
        for (int num : nums)
            max = Math.max(num, max);
        int[] points = new int[max + 1];
        for (int num : nums)
            points[num] += num;
        int prev2 = 0;
        int prev1 = 0;
        for (int i = 0; i <=max; i++) {
            int pick = points[i] + prev2;
            int notpick = prev1;
            int curr = Math.max(pick, notpick);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
