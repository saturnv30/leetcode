class Solution {
    public int splitArray(int[] nums, int k) {
        // 二分答案：查找最小的“每段和上限”
        int left = 0;   // 答案下界：至少是数组最大值
        int right = 0;  // 答案上界：整个数组的和
        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }

        while (left < right) {
            int mid = left + (right - left) / 2;  // 当前尝试的上限
            if (countSubarrays(nums, mid) <= k) {
                right = mid;      // 可行，尝试更小的上限
            } else {
                left = mid + 1;   // 段数太多，上限必须调大
            }
        }
        return left;
    }

    // 贪心：每段和不超过 maxSum 时，最少需要分几段
    private int countSubarrays(int[] nums, int maxSum) {
        int count = 1;       // 当前段数
        int currentSum = 0;  // 当前段的和
        for (int num : nums) {
            if (currentSum + num > maxSum) {  // 装不下，开新段
                count++;
                currentSum = 0;
            }
            currentSum += num;
        }
        return count;
    }
}
// 复杂度：时间 O(n log S)，S 为数组元素总和，二分 O(log S) 次，每次遍历数组 O(n)。空间 O(1)，只用了几个变量。
// 上限越大，需要的段数越少，具有单调性，所以可以二分答案。对每个上限，贪心地尽量装满每一段，算出最少段数；段数不超过 k 就缩小上限，否则增大上限。