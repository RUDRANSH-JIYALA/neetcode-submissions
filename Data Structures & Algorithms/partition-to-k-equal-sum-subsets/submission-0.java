class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int total = 0;

        for (int num : nums) {
            total += num;
        }

        if (total % k != 0) {
            return false;
        }

        int target = total / k;

        Arrays.sort(nums);

        if (nums[nums.length - 1] > target) {
            return false;
        }

        reverse(nums);

        int[] buckets = new int[k];

        return solve(nums, buckets, 0, target);
    }

    private boolean solve(int[] nums, int[] buckets, int index, int target) {

        if (index == nums.length) {
            return true;
        }

        for (int i = 0; i < buckets.length; i++) {

            if (buckets[i] + nums[index] <= target) {

                buckets[i] += nums[index];

                if (solve(nums, buckets, index + 1, target)) {
                    return true;
                }

                buckets[i] -= nums[index];
            }

            if (buckets[i] == 0) {
                break;
            }
        }

        return false;
    }

    private void reverse(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}