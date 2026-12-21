class Solution {
    public int minTime(int[] time, int m) {
        // 二分答案：找最小的"单日耗时上限"
        int left = 0;               // 下界：题目全靠求助
        int right = 0;              // 上界：所有题耗时总和，一定可行
        for (int cost : time) {
            right += cost;
        }

        while (left < right) {
            int limit = left + (right - left) / 2;
            if (canFinish(time, m, limit)) {
                right = limit;      // 可行，试更小的上限
            } else {
                left = limit + 1;   // 不可行，放大上限
            }
        }
        return left;
    }

    // 贪心：每天上限为 limit 时，能否在 m 天内做完
    private boolean canFinish(int[] time, int m, int limit) {
        int days = 1;       // 已用天数
        int daySum = 0;     // 当天自己做的总耗时（不含求助的题）
        int dayMax = 0;     // 当天最耗时的题，留给求助

        for (int cost : time) {
            // 新题和当前最大值比较，较小的那个自己做
            int selfCost = Math.min(dayMax, cost);

            if (daySum + selfCost <= limit) {
                daySum += selfCost;
                dayMax = Math.max(dayMax, cost);
            } else {
                // 放不下，开新的一天，这道题先用求助
                days++;
                daySum = 0;
                dayMax = cost;
            }
        }
        return days <= m;
    }
}
// 复杂度： 时间 O(n log S)，其中 n 是题目数、S 是总耗时，因为二分 O(log S) 次，每次线性扫描 O(n)；空间 O(1)。

// 面试时可以这样讲： "上限越大，需要的天数越少，具有单调性，所以二分上限；对每个上限贪心地往当天塞题，并把当天最耗时的题留给求助，看天数是否不超过 m。"