class Solution {
    public int maxSum(int[] nums) {
        int bestSum = -1;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (largestDigit(nums[i]) == largestDigit(nums[j])) {
                    bestSum = Math.max(bestSum, nums[i] + nums[j]);
                }
            }
        }

        return bestSum;
    }

    private int largestDigit(int number) {
        int largest = 0;

        while (number > 0) {
            int digit = number % 10;
            largest = Math.max(largest, digit);
            number /= 10;
        }

        return largest;
    }
}
