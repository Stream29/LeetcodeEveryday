package io.github.stream29.d20250507

import io.github.stream29.d20250115.ListNode

/*
61. 旋转链表
已解答
中等
相关标签
相关企业
给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。



示例 1：


输入：head = [1,2,3,4,5], k = 2
输出：[4,5,1,2,3]
示例 2：


输入：head = [0,1,2], k = 4
输出：[2,0,1]


提示：

链表中节点的数目在范围 [0, 500] 内
-100 <= Node.val <= 100
0 <= k <= 2 * 109
 */

fun rotateRight(begin: ListNode?, k: Int): ListNode? {
    var prev: ListNode?
    var now: ListNode? = begin
    var length = 0
    while (true) {
        prev = now
        now = now?.next
        length++
        if (now == null) {
            prev?.next = begin
            break
        }
    }
    val newBack = begin.next(length - (k + 1) % length)
    val newBegin = newBack?.next
    newBack?.next = null
    return newBegin
}

fun ListNode?.next(length: Int): ListNode? = if (length == 0) this else this?.next?.next(length - 1)