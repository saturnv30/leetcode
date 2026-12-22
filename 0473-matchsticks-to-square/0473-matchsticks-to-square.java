class Solution {
    public boolean makesquare(int[] matchsticks) {
        int totalLen = Arrays.stream(matchsticks).sum();
        // 总长度必须能被 4 整除
        if (totalLen % 4 != 0) {
            return false;
        }
        // 升序排序，dfs 中从后往前取，即先放长火柴，更早剪枝
        Arrays.sort(matchsticks);

        int[] edges = new int[4]; // 4 条边当前的长度
        return dfs(0, matchsticks, edges, totalLen / 4);
    }

    // index: 已经放好的火柴数量；len: 每条边的目标长度
    public boolean dfs(int index, int[] matchsticks, int[] edges, int len) {
        // 全部放完：每条边都不超过 len 且总和为 4 * len，所以都等于 len
        if (index == matchsticks.length) {
            return true;
        }

        int stick = matchsticks[matchsticks.length - 1 - index]; // 当前要放的火柴

        for (int i = 0; i < 4; i++) {
            // 剪枝 1：放进去会超长
            if (edges[i] + stick > len) {
                continue;
            }
            // 剪枝 2：和前一条边长度相同，结果一样，不用重复尝试
            if (i > 0 && edges[i] == edges[i - 1]) {
                continue;
            }

            edges[i] += stick; // 选择
            if (dfs(index + 1, matchsticks, edges, len)) {
                return true;
            }
            edges[i] -= stick; // 撤销
        }
        return false;
    }
}
// 复杂度： 时间最坏 O(4ⁿ)，因为每根火柴最多有 4 种放法，剪枝后实际远小于这个上界；空间 O(n)，主要是递归栈。