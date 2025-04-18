package io.github.stream29.d20250418

import io.github.stream29.d20250115.ListNode

/*
19. 删除链表的倒数第 N 个结点
已解答
中等
相关标签
相关企业
提示
给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。



示例 1：


输入：head = [1,2,3,4,5], n = 2
输出：[1,2,3,5]
示例 2：

输入：head = [1], n = 1
输出：[]
示例 3：

输入：head = [1,2], n = 1
输出：[1]


提示：

链表中结点的数目为 sz
1 <= sz <= 30
0 <= Node.val <= 100
1 <= n <= sz


进阶：你能尝试使用一趟扫描实现吗？
 */

fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
    val holder = ListNode(114514).apply { next = head }
    var slow = holder ?: null
    var fast = holder.next(n)
    while (fast?.next != null) {
        slow = slow?.next
        fast = fast.next
    }
    slow?.next = slow.next?.next
    return holder.next
}

fun ListNode.next(length: Int): ListNode? = if (length == 0) this else next?.next(length - 1)