package io.github.stream29.d20250722

import io.github.stream29.d20250115.ListNode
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

/*
148. 排序链表
已解答
中等
相关标签
premium lock icon
相关企业
给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。



示例 1：


输入：head = [4,2,1,3]
输出：[1,2,3,4]
示例 2：


输入：head = [-1,5,3,4,0]
输出：[-1,0,3,4,5]
示例 3：

输入：head = []
输出：[]


提示：

链表中节点的数目在范围 [0, 5 * 104] 内
-105 <= Node.val <= 105


进阶：你可以在 O(n log n) 时间复杂度和常数级空间复杂度下，对链表进行排序吗？
 */
fun sortList(head: ListNode?): ListNode? {
    fun merge(a: ListNode?, b: ListNode?): ListNode? {
        if (a == null) return b
        if (b == null) return a
        if (a.`val` < b.`val`) {
            a.next = merge(a.next, b)
            return a
        } else {
            b.next = merge(a, b.next)
            return b
        }
    }
    fun impl(front: ListNode?): ListNode? {
        var slow = front ?: return front
        var fast = front.next ?: return front
        while (true) {
            fast = fast.next?.next ?: break
            slow = slow.next!!
        }
        val mid = slow.next!!
        slow.next = null
        val left = impl(front)
        val right = impl(mid)
        return merge(left, right)
    }
    return impl(head)
}