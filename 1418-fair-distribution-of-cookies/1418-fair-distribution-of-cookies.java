class Solution {
    private int[] cookies;                // 每包饼干的数量（升序）
    private int[] children;               // children[i]：第 i 个孩子目前拿到的总数
    private int best = Integer.MAX_VALUE; // 目前找到的最小不公平程度

    public int distributeCookies(int[] cookies, int k) {
        Arrays.sort(cookies);             // 排序后从后往前发，即先发大包，剪枝更早生效
        this.cookies = cookies;
        this.children = new int[k];
        dfs(cookies.length - 1, 0);
        return best;
    }

    // index：当前要分的是第几包
    // currentMax：目前拿得最多的孩子的饼干数
    private void dfs(int index, int currentMax) {
        // 全部分完，更新答案
        if (index < 0) {
            best = Math.min(best, currentMax);
            return;
        }

        for (int i = 0; i < children.length; i++) {
            int newTotal = children[i] + cookies[index];

            // 剪枝 1：只有可能优于 best 时才继续
            if (newTotal < best) {
                children[i] = newTotal;               // 选择
                dfs(index - 1, Math.max(currentMax, newTotal));
                children[i] -= cookies[index];        // 撤销
            }

            // 剪枝 2：空手的孩子彼此等价，只需尝试第一个
            if (children[i] == 0) {
                break;
            }
        }
    }
}
// 复杂度：最坏时间 O(k^n)（n 包饼干每包有 k 种分法，排序开销可忽略，剪枝后实际快很多）；空间 O(n + k)，来自递归栈和 children 数组（不计排序的额外开销）。