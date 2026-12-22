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