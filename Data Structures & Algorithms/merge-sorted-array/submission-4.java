class Solution {
    /**
     * 思路：从后往前 merge（merge sort 的 merge 步骤）
     *
     * 为什么从后往前：
     * - nums1 的空位在末尾，每次把较大的数放到最后
     * - 写入位置 k 总在 i 后面（k = i + j + 1），不会覆盖还没比较的 nums1 元素
     * - 不需要额外数组，空间 O(1)
     *
     * 时间 O(m + n)，空间 O(1)
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;      // nums1 有效部分的末尾
        int j = n - 1;      // nums2 的末尾
        int k = m + n - 1;  // nums1 中要写入的位置

        // 只要 nums2 还有数没放，就继续
        // - nums2 先放完（j < 0）：nums1 剩下的本来就在正确位置，不用动
        // - nums1 先用完（i < 0）：继续把 nums2 剩下的放进去
        while (j >= 0) {
            // i >= 0 必须写在前面：
            // nums1 可能先用完（如 m = 0，或 nums2 的数都更小），这时 i = -1
            // && 短路，i < 0 时不会执行 nums1[i]，避免越界
            // 例：nums1 = [10,20,0,0]，nums2 = [1,2]
            //     放完 20、10 后 i = -1，之后走 else，放 2、1
            if (i >= 0 && nums1[i] >= nums2[j]) {
                nums1[k] = nums1[i];  // 注意是 nums1[i]，不是 nums2[i]
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }
}
