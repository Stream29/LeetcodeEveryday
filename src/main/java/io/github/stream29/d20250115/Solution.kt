package io.github.stream29.d20250115

/*
141. 环形链表
简单
相关标签
相关企业
给你一个链表的头节点 head ，判断链表中是否有环。

如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。注意：pos 不作为参数进行传递 。仅仅是为了标识链表的实际情况。

如果链表中存在环 ，则返回 true 。 否则，返回 false 。



示例 1：



输入：head = [3,2,0,-4], pos = 1
输出：true
解释：链表中有一个环，其尾部连接到第二个节点。
示例 2：



输入：head = [1,2], pos = 0
输出：true
解释：链表中有一个环，其尾部连接到第一个节点。
示例 3：



输入：head = [1], pos = -1
输出：false
解释：链表中没有环。


提示：

链表中节点的数目范围是 [0, 104]
-105 <= Node.val <= 105
pos 为 -1 或者链表中的一个 有效索引 。


进阶：你能用 O(1)（即，常量）内存解决此问题吗？
 */

class ListNode(var `val`: Int) {
    companion object
    var next: ListNode? = null
    override fun toString(): String {
        return "$`val` -> ${next?.toString()}"
    }
}

fun ListNode.Companion.of(vararg values: Int): ListNode? {
    if (values.isEmpty()) return null
    val iterator = values.iterator()
    val head = ListNode(iterator.next())
    var current = head
    iterator.forEach { value ->
        current.next = ListNode(value)
        current = current.next!!
    }
    return head
}

fun hasCycle(head: ListNode?): Boolean {
    head ?: return false
    var slow: ListNode = head
    var fast = slow.next
    while (true) {
        if (fast == null) return false
        fast = fast.next
        if (fast == null) return false
        fast = fast.next
        slow = slow.next!!
        if (fast == slow) return true
    }
}

/*
2. 两数相加
中等
相关标签
相关企业
给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。

请你将两个数相加，并以相同形式返回一个表示和的链表。

你可以假设除了数字 0 之外，这两个数都不会以 0 开头。



示例 1：


输入：l1 = [2,4,3], l2 = [5,6,4]
输出：[7,0,8]
解释：342 + 465 = 807.
示例 2：

输入：l1 = [0], l2 = [0]
输出：[0]
示例 3：

输入：l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
输出：[8,9,9,9,0,0,0,1]


提示：

每个链表中的节点数在范围 [1, 100] 内
0 <= Node.val <= 9
题目数据保证列表表示的数字不含前导零
 */
fun addTwoNumbersCarrying(l1: ListNode?, l2: ListNode?, carry: Int): ListNode? {
    if (l1 == null && l2 == null) {
        return if (carry == 0) null else ListNode(carry)
    }
    val sum = (l1?.`val` ?: 0) + (l2?.`val` ?: 0) + carry
    val node = ListNode(sum % 10)
    node.next = addTwoNumbersCarrying(l1?.next, l2?.next, sum / 10)
    return node
}

fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
    return addTwoNumbersCarrying(l1, l2, 0)
}