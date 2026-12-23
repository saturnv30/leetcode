class Solution {
    private int best; // 目前找到的最优答案

    public int minimumTimeRequired(int[] jobs, int k) {
        Arrays.sort(jobs); // 升序排序，从后往前先分大任务
        best = Integer.MAX_VALUE;
        assign(jobs, jobs.length - 1, new int[k], 0);
        return best;
    }

    private void assign(int[] jobs, int index, int[] workloads, int currentMax) {
        if (index < 0) { // 全部分完
            best = currentMax;
            return;
        }

        for (int worker = 0; worker < workloads.length; worker++) {
            int newLoad = workloads[worker] + jobs[index];
            if (newLoad >= best) continue; // 剪枝1：不会更优

            workloads[worker] = newLoad;               // 选择
            assign(jobs, index - 1, workloads, Math.max(currentMax, newLoad));
            workloads[worker] -= jobs[index];          // 撤销

            if (workloads[worker] == 0) break;         // 剪枝2：空闲工人等价
        }
    }
}