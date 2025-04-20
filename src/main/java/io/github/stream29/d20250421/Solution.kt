package io.github.stream29.d20250421

import io.github.stream29.d20250115.ListNode

/*
82. 删除排序链表中的重复元素 II
中等
相关标签
相关企业
给定一个已排序的链表的头 head ， 删除原始链表中所有重复数字的节点，只留下不同的数字 。返回 已排序的链表 。



示例 1：


输入：head = [1,2,3,3,4,4,5]
输出：[1,2,5]
示例 2：


输入：head = [1,1,1,2,3]
输出：[2,3]


提示：

链表中节点数目在范围 [0, 300] 内
-100 <= Node.val <= 100
题目数据保证链表已经按升序 排列
 */

fun deleteDuplicates(head: ListNode?): ListNode? {
    val holder = ListNode(114514).apply { next = head }
    deleteDuplicatesHolding(holder)
    return holder.next
}

fun deleteDuplicatesHolding(holder: ListNode) {
    val frontValue = holder.next?.`val` ?: return
    val nextValue = holder.next?.next?.`val` ?: return
    if (frontValue == nextValue) {
        while (holder.next?.`val` == frontValue)
            holder.next = holder.next?.next
        deleteDuplicatesHolding(holder)
    } else {
        deleteDuplicatesHolding(holder.next!!)
    }
}