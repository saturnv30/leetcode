class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        // 答案一定是长度为 k 的连续窗口，所以只需二分找窗口的起点
        int left = 0;
        int right = arr.length - k;   // 起点最大只能到 n - k

        while (left < right) {
            int mid = left + (right - left) / 2;

            // 比较窗口左端 arr[mid] 和窗口右侧下一个数 arr[mid + k]，谁离 x 更近
            if (x - arr[mid] > arr[mid + k] - x) {
                left = mid + 1;       // 右边更近，窗口右移
            } else {
                right = mid;          // 左边更近或一样近（取较小值），mid 可能就是答案
            }
        }

        // left 即最优起点，取出 k 个数
        List<Integer> result = new ArrayList<>();
        for (int i = left; i < left + k; i++) {
            result.add(arr[i]);
        }
        return result;
    }
}
/**
复杂度：二分起点 O(log(n−k))，收集结果 O(k)，总时间 O(log(n−k) + k)；除返回结果外，额外空间 O(1)。

面试时这样讲："答案是一个长度为 k 的连续窗口，我二分它的起点。每次比较 arr[mid] 和 arr[mid+k]，两者不能同时入选，右边严格更近就右移，否则保留左边。"

可能被追问：为什么不用 Math.abs？ 遇到重复值会判断错。例如 arr=[1,1,2,2,2], k=2, x=2，第一次比较时 arr[mid] 和 arr[mid+k] 可能相等，而 x 在它们右侧；带符号的差能正确右移，绝对值相等则会错误地留在左边。
 */