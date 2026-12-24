class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double res = 1.0 * n;

        for (int i = 0; i < n; i++) {
            int mx = nums[i];
            int mn = nums[i];

            for (int j = i + 1; j < n; j++) {
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);

                res += (1.0 * mx) / mn;
            }
        }

        return res;
    }
}