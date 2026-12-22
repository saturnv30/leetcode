class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = Arrays.stream(nums).sum();
        if (sum % k != 0) return false;   // 总和无法平分

        Arrays.sort(nums);                // 升序排序，倒着取就是从大到小
        return backtrack(nums, nums.length - 1, new int[k], sum / k);
    }

    // 尝试把 nums[index] 放进某个桶
    private boolean backtrack(int[] nums, int index, int[] buckets, int target) {
        if (index < 0) return true;       // 所有数都放下了

        for (int i = 0; i < buckets.length; i++) {
            if (buckets[i] + nums[index] > target) continue;   // 超出目标
            if (i > 0 && buckets[i] == buckets[i - 1]) continue; // 等价的桶

            buckets[i] += nums[index];
            if (backtrack(nums, index - 1, buckets, target)) return true;
            buckets[i] -= nums[index];    // 撤销
        }
        return false;
    }
}