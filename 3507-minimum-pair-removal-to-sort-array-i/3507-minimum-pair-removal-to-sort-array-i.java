class Solution {
    public boolean isSorted(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) return false;
        }
        return true;
    }

    public int minimumPairRemoval(int[] nums) {
        int operations = 0;

        while (!isSorted(nums)) {
            int minSum = Integer.MAX_VALUE;
            int idx = 0;

            for (int i = 0; i < nums.length - 1; i++) {
                int sum = nums[i] + nums[i + 1];
                if (sum < minSum) {
                    minSum = sum;
                    idx = i;
                }
            }

            int[] newNums = new int[nums.length - 1];
            int k = 0;

            for (int i = 0; i < nums.length; i++) {
                if (i == idx) {
                    newNums[k++] = nums[i] + nums[i + 1];
                    i++;
                } else {
                    newNums[k++] = nums[i];
                }
            }

            nums = newNums;
            operations++;
        }

        return operations;
    }
}