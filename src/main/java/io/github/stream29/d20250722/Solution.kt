package io.github.stream29.d20250722

import io.github.stream29.d20250510.TreeNode

/*
108. 将有序数组转换为二叉搜索树
已解答
简单
相关标签
premium lock icon
相关企业
给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 平衡 二叉搜索树。



示例 1：


输入：nums = [-10,-3,0,5,9]
输出：[0,-3,9,-10,null,5]
解释：[0,-10,5,null,-3,null,9] 也将被视为正确答案：

示例 2：


输入：nums = [1,3]
输出：[3,1]
解释：[1,null,3] 和 [3,1] 都是高度平衡二叉搜索树。


提示：

1 <= nums.length <= 104
-104 <= nums[i] <= 104
nums 按 严格递增 顺序排列
 */
fun sortedArrayToBST(nums: IntArray): TreeNode? {
    fun impl(data: IntArray, begin: Int, end: Int): TreeNode? {
        if (begin >= end) return null
        val mid = begin + (end - begin) / 2
        val node = TreeNode(data[mid])
        node.left = impl(data, begin, mid)
        node.right = impl(data, mid + 1, end)
        return node
    }
    return impl(nums, 0, nums.size)
}