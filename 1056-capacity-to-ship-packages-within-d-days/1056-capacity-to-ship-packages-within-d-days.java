class Solution {
    public int shipWithinDays(int[] ws, int d) {
        // 二分搜索最小运力，范围是 [最重的包裹, 总重量]
        int left = 0;   // 下界：至少装得下最重的包裹
        int right = 0;  // 上界：一天运完所有包裹
        for (int w : ws) {
            left = Math.max(left, w);
            right += w;
        }

        while (left < right) {
            int mid = left + (right - left) / 2;  // 当前尝试的运力
            if (daysNeeded(ws, mid) <= d) {
                right = mid;      // 能按时运完，尝试更小的运力
            } else {
                left = mid + 1;   // 运不完，必须加大运力
            }
        }
        return left;
    }

    // 贪心：给定运力 capacity，每天尽量多装，返回需要的天数
    private int daysNeeded(int[] ws, int capacity) {
        int days = 1;  // 当前是第几天
        int load = 0;  // 当天已装重量
        for (int w : ws) {
            if (load + w > capacity) {  // 装不下，换下一天
                days++;
                load = 0;
            }
            load += w;
        }
        return days;
    }
}
// 复杂度：时间 O(n log S)，n 是包裹数，S 是总重量，因为二分 O(log S) 轮、每轮遍历一次数组。空间 O(1)，只用了几个变量。
// 运力 t 越大，需要的天数越少（单调不增）。所以存在一个分界点：小于它运不完，大于等于它都能运完。我们二分找这个点。