class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for(int num : nums){
            total += num;
        }

        long min = Long.MAX_VALUE;
        long prefSum = 0;
        int ans = 0;
        for(int i = 0; i < n; i++){
            prefSum += nums[i];
            long sufSum = total - prefSum;

            long pref = prefSum / (i + 1);
            long suf = (i == n - 1) ? 0 : sufSum / (n - i - 1);

            long diff = Math.abs(pref - suf);

            if(diff < min){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}