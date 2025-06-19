package io.github.stream29.d20250619
class Node(var `val`: Int) {
    var left: Node? = null
    var right: Node? = null
    var next: Node? = null
}

/*
117. 填充每个节点的下一个右侧节点指针 II
已解答
中等
相关标签
premium lock icon
相关企业
给定一个二叉树：

struct Node {
  int val;
  Node *left;
  Node *right;
  Node *next;
}
填充它的每个 next 指针，让这个指针指向其下一个右侧节点。如果找不到下一个右侧节点，则将 next 指针设置为 NULL 。

初始状态下，所有 next 指针都被设置为 NULL 。



示例 1：


输入：root = [1,2,3,4,5,null,7]
输出：[1,#,2,3,#,4,5,7,#]
解释：给定二叉树如图 A 所示，你的函数应该填充它的每个 next 指针，以指向其下一个右侧节点，如图 B 所示。序列化输出按层序遍历顺序（由 next 指针连接），'#' 表示每层的末尾。
示例 2：

输入：root = []
输出：[]


提示：

树中的节点数在范围 [0, 6000] 内
-100 <= Node.val <= 100
进阶：

你只能使用常量级额外空间。
使用递归解题也符合要求，本题中递归程序的隐式栈空间不计入额外空间复杂度。
 */

fun connect(root: Node?): Node? {
    if (root == null) return null
    connect(listOf(root))
    return root
}

fun connect(root: List<Node>) {
    val collector = mutableListOf<Node>()
    var prev = root.firstOrNull() ?: return
    prev.left?.let { collector.add(it) }
    prev.right?.let { collector.add(it) }
    for (node in root.drop(1)) {
        prev.next = node
        prev = node
        prev.left?.let { collector.add(it) }
        prev.right?.let { collector.add(it) }
    }
    connect(collector)
}