package io.github.stream29.d20250116

import io.github.stream29.d20250115.ListNode

/*

代码
测试用例
测试结果
测试结果
21. 合并两个有序链表
简单
相关标签
相关企业
将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。



示例 1：


输入：l1 = [1,2,4], l2 = [1,3,4]
输出：[1,1,2,3,4,4]
示例 2：

输入：l1 = [], l2 = []
输出：[]
示例 3：

输入：l1 = [], l2 = [0]
输出：[0]


提示：

两个链表的节点数目范围是 [0, 50]
-100 <= Node.val <= 100
l1 和 l2 均按 非递减顺序 排列
 */

fun mergeTwoLists(list1: ListNode?, list2: ListNode?): ListNode? {
    if (list1 == null) return list2
    if (list2 == null) return list1
    return if (list1.`val` < list2.`val`) {
        list1.also { it.next = mergeTwoLists(it.next, list2) }
    } else {
        list2.also { it.next = mergeTwoLists(list1, it.next) }
    }
}