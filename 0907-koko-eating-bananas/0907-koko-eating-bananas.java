class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // 速度的取值范围：最慢 1 根/小时，最快等于最大的那一堆（一小时吃完最大堆）
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        // 在 [left, right] 里二分查找最小的可行速度
        int ans = right; // 兜底答案，其实 right 一定可行
        while (left <= right) {
            int mid = left + (right - left) / 2; // 防止溢出的写法
            if (canFinish(piles, h, mid)) {
                // 当前速度可行，记录答案，尝试更小的速度
                ans = mid;
                right = mid - 1;
            } else {
                // 当前速度太慢，吃不完，加快速度
                left = mid + 1;
            }
        }
        return ans;
    }

    // 判断：以 speed 的速度，能否在 h 小时内吃完所有香蕉
    private boolean canFinish(int[] piles, int h, int speed) {
        long hoursNeeded = 0; // 用 long，防止堆数多、堆很大时总和溢出 int
        for (int pile : piles) {
            // 向上取整：吃完这一堆需要的小时数
            hoursNeeded += (pile + speed - 1) / speed;
        }
        return hoursNeeded <= h;
    }
}
// 复杂度：时间 O(n log M)，n 是堆数，M 是最大堆的香蕉数，因为二分 O(log M) 次，每次遍历所有堆；空间 O(1)，只用了几个变量。
// "答案具有单调性，所以在速度范围上二分，每次用 O(n) 验证当前速度是否可行，找最小的可行值。"