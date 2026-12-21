class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // 1. 区间按左端点从小到大排序
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. 查询也从小到大排序，同时记住原下标
        int queryCount = queries.length;
        int[][] sortedQueries = new int[queryCount][2]; // {查询值, 原下标}
        for (int i = 0; i < queryCount; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        // 3. 最小堆 {区间长度, 右端点}，堆顶是最短的区间
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[queryCount];
        int nextInterval = 0; // 下一个还没入堆的区间

        for (int[] current : sortedQueries) {
            int query = current[0];
            int originalIndex = current[1];

            // 4. 加入：左端点 <= query 的区间全部入堆
            while (nextInterval < intervals.length && intervals[nextInterval][0] <= query) {
                int left = intervals[nextInterval][0];
                int right = intervals[nextInterval][1];
                minHeap.offer(new int[] {right - left + 1, right});
                nextInterval++;
            }

            // 5. 清理：堆顶右端点 < query，说明已过期，弹出
            while (!minHeap.isEmpty() && minHeap.peek()[1] < query) {
                minHeap.poll();
            }

            // 6. 记录：堆顶即答案，堆空则为 -1
            result[originalIndex] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }

        return result;
    }
}
/**
复杂度： 设区间数为 n、查询数为 m，时间复杂度 O(n log n + m log m)，来自两次排序，以及每个区间最多入堆、出堆各一次。
空间复杂度 O(n + m)，用于堆、排序后的查询和结果数组。
 */