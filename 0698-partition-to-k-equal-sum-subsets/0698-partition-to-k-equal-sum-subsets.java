// 把数组里的数看成球，准备 k 个桶，每个桶的目标和是 sum / k。依次决定每个球放进哪个桶，放不下就回溯。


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
            if (buckets[i] + nums[index] > target) continue;   // 剪枝1: 剪枝：从大到小放： 大数选择少，能更早发现死路。超出目标
            if (i > 0 && buckets[i] == buckets[i - 1]) continue; // 剪枝2:  等价的桶 跳过相同的桶： 相邻两个桶当前和相同，放哪个都一样，只试一次。

            buckets[i] += nums[index];
            if (backtrack(nums, index - 1, buckets, target)) return true;
            buckets[i] -= nums[index];    // 撤销
        }
        return false;
    }
}
// 复杂度 时间最坏 O(k^n)，每个数最多尝试 k 个桶；空间 O(n + k)，来自递归栈和桶数组。