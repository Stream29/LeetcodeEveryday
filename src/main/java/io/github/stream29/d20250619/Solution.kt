package io.github.stream29.d20250619

import io.github.stream29.d20250510.TreeNode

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

/*
114. 二叉树展开为链表
已解答
中等
相关标签
premium lock icon
相关企业
提示
给你二叉树的根结点 root ，请你将它展开为一个单链表：

展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
展开后的单链表应该与二叉树 先序遍历 顺序相同。


示例 1：


输入：root = [1,2,5,3,4,null,6]
输出：[1,null,2,null,3,null,4,null,5,null,6]
示例 2：

输入：root = []
输出：[]
示例 3：

输入：root = [0]
输出：[0]


提示：

树中结点数在范围 [0, 2000] 内
-100 <= Node.val <= 100


进阶：你可以使用原地算法（O(1) 额外空间）展开这棵树吗？
 */

fun flatten(root: TreeNode?): Unit {
    if (root == null) return
    flattenWithEnd(root)
}

fun flattenWithEnd(root: TreeNode): TreeNode {
    if (root.left == null) {
        return if (root.right == null) root
        else flattenWithEnd(root.right!!)
    }
    if (root.right == null) {
        root.right = root.left
        root.left = null
        return flattenWithEnd(root.right!!)
    }
    val left = root.left!!
    val right = root.right!!
    val leftEnd = flattenWithEnd(left)
    val rightEnd = flattenWithEnd(right)
    leftEnd.right = right
    root.left = null
    root.right = left
    return rightEnd
}

/*
112. 路径总和
已解答
简单
相关标签
premium lock icon
相关企业
给你二叉树的根节点 root 和一个表示目标和的整数 targetSum 。判断该树中是否存在 根节点到叶子节点 的路径，这条路径上所有节点值相加等于目标和 targetSum 。如果存在，返回 true ；否则，返回 false 。

叶子节点 是指没有子节点的节点。



示例 1：


输入：root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
输出：true
解释：等于目标和的根节点到叶节点路径如上图所示。
示例 2：


输入：root = [1,2,3], targetSum = 5
输出：false
解释：树中存在两条根节点到叶子节点的路径：
(1 --> 2): 和为 3
(1 --> 3): 和为 4
不存在 sum = 5 的根节点到叶子节点的路径。
示例 3：

输入：root = [], targetSum = 0
输出：false
解释：由于树是空的，所以不存在根节点到叶子节点的路径。


提示：

树中节点的数目在范围 [0, 5000] 内
-1000 <= Node.val <= 1000
-1000 <= targetSum <= 1000
 */
fun hasPathSum(root: TreeNode?, targetSum: Int): Boolean {
    if (root == null) return false
    if (root.left == null && root.right == null) return targetSum == root.`val`
    return hasPathSum(root.left, targetSum - root.`val`) || hasPathSum(root.right, targetSum - root.`val`)
}

/*
129. 求根节点到叶节点数字之和
已解答
中等
相关标签
premium lock icon
相关企业
给你一个二叉树的根节点 root ，树中每个节点都存放有一个 0 到 9 之间的数字。
每条从根节点到叶节点的路径都代表一个数字：

例如，从根节点到叶节点的路径 1 -> 2 -> 3 表示数字 123 。
计算从根节点到叶节点生成的 所有数字之和 。

叶节点 是指没有子节点的节点。



示例 1：


输入：root = [1,2,3]
输出：25
解释：
从根到叶子节点路径 1->2 代表数字 12
从根到叶子节点路径 1->3 代表数字 13
因此，数字总和 = 12 + 13 = 25
示例 2：


输入：root = [4,9,0,5,1]
输出：1026
解释：
从根到叶子节点路径 4->9->5 代表数字 495
从根到叶子节点路径 4->9->1 代表数字 491
从根到叶子节点路径 4->0 代表数字 40
因此，数字总和 = 495 + 491 + 40 = 1026


提示：

树中节点的数目在范围 [1, 1000] 内
0 <= Node.val <= 9
树的深度不超过 10
 */

fun sumNumbers(root: TreeNode?): Int {
    return sumNumbers(0, root ?: return 0)
}

fun sumNumbers(base: Int, root: TreeNode): Int {
    val newBase = base * 10 + root.`val`
    if (root.left == null && root.right == null) return newBase
    return (root.left?.let { sumNumbers(newBase, it) } ?: 0) +
            (root.right?.let { sumNumbers(newBase, it) } ?: 0)
}

/*
124. 二叉树中的最大路径和
已解答
困难
相关标签
premium lock icon
相关企业
二叉树中的 路径 被定义为一条节点序列，序列中每对相邻节点之间都存在一条边。同一个节点在一条路径序列中 至多出现一次 。该路径 至少包含一个 节点，且不一定经过根节点。

路径和 是路径中各节点值的总和。

给你一个二叉树的根节点 root ，返回其 最大路径和 。



示例 1：


输入：root = [1,2,3]
输出：6
解释：最优路径是 2 -> 1 -> 3 ，路径和为 2 + 1 + 3 = 6
示例 2：


输入：root = [-10,9,20,null,null,15,7]
输出：42
解释：最优路径是 15 -> 20 -> 7 ，路径和为 15 + 20 + 7 = 42


提示：

树中节点数目范围是 [1, 3 * 104]
-1000 <= Node.val <= 1000
 */

fun maxPathSum(root: TreeNode?): Int {
    var globalMax = Int.MIN_VALUE
    fun maxPathSumFromRoot(root: TreeNode?): Int {
        root ?: return 0
        val leftValue = maxPathSumFromRoot(root.left)
        val rightValue = maxPathSumFromRoot(root.right)
        val currentValue = maxOf(
            root.`val`,
            root.`val` + leftValue,
            root.`val` + rightValue,
            root.`val` + leftValue + rightValue,
        )
        globalMax = maxOf(globalMax, currentValue)
        return maxOf(
            root.`val`,
            root.`val` + leftValue,
            root.`val` + rightValue,
        )
    }
    maxPathSumFromRoot(root)
    return globalMax
}

/*
173. 二叉搜索树迭代器
已解答
中等
相关标签
premium lock icon
相关企业
实现一个二叉搜索树迭代器类BSTIterator ，表示一个按中序遍历二叉搜索树（BST）的迭代器：
BSTIterator(TreeNode root) 初始化 BSTIterator 类的一个对象。BST 的根节点 root 会作为构造函数的一部分给出。指针应初始化为一个不存在于 BST 中的数字，且该数字小于 BST 中的任何元素。
boolean hasNext() 如果向指针右侧遍历存在数字，则返回 true ；否则返回 false 。
int next()将指针向右移动，然后返回指针处的数字。
注意，指针初始化为一个不存在于 BST 中的数字，所以对 next() 的首次调用将返回 BST 中的最小元素。

你可以假设 next() 调用总是有效的，也就是说，当调用 next() 时，BST 的中序遍历中至少存在一个下一个数字。



示例：


输入
["BSTIterator", "next", "next", "hasNext", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
[[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]
输出
[null, 3, 7, true, 9, true, 15, true, 20, false]

解释
BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]);
bSTIterator.next();    // 返回 3
bSTIterator.next();    // 返回 7
bSTIterator.hasNext(); // 返回 True
bSTIterator.next();    // 返回 9
bSTIterator.hasNext(); // 返回 True
bSTIterator.next();    // 返回 15
bSTIterator.hasNext(); // 返回 True
bSTIterator.next();    // 返回 20
bSTIterator.hasNext(); // 返回 False


提示：

树中节点的数目在范围 [1, 105] 内
0 <= Node.val <= 106
最多调用 105 次 hasNext 和 next 操作


进阶：

你可以设计一个满足下述条件的解决方案吗？next() 和 hasNext() 操作均摊时间复杂度为 O(1) ，并使用 O(h) 内存。其中 h 是树的高度。
 */
class BSTIterator(root: TreeNode?) :
    Iterator<Int> by (
            sequence {
                suspend fun SequenceScope<Int>.iterate(root: TreeNode?) {
                    if (root == null) return
                    iterate(root.left)
                    yield(root.`val`)
                    iterate(root.right)
                }
                iterate(root)
            }.iterator()
            )

/*
222. 完全二叉树的节点个数
已解答
简单
相关标签
premium lock icon
相关企业
给你一棵 完全二叉树 的根节点 root ，求出该树的节点个数。

完全二叉树 的定义如下：在完全二叉树中，除了最底层节点可能没填满外，其余每层节点数都达到最大值，并且最下面一层的节点都集中在该层最左边的若干位置。若最底层为第 h 层（从第 0 层开始），则该层包含 1~ 2h 个节点。



示例 1：


输入：root = [1,2,3,4,5,6]
输出：6
示例 2：

输入：root = []
输出：0
示例 3：

输入：root = [1]
输出：1


提示：

树中节点的数目范围是[0, 5 * 104]
0 <= Node.val <= 5 * 104
题目数据保证输入的树是 完全二叉树


进阶：遍历树来统计节点是一种时间复杂度为 O(n) 的简单解决方案。你可以设计一个更快的算法吗？
 */
fun countNodes(root: TreeNode?): Int {
    if (root == null) return 0
    return 1 + countNodes(root.left) + countNodes(root.right)
}

/*
236. 二叉树的最近公共祖先
已解答
中等
相关标签
premium lock icon
相关企业
给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。

百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”



示例 1：


输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
输出：3
解释：节点 5 和节点 1 的最近公共祖先是节点 3 。
示例 2：


输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
输出：5
解释：节点 5 和节点 4 的最近公共祖先是节点 5 。因为根据定义最近公共祖先节点可以为节点本身。
示例 3：

输入：root = [1,2], p = 1, q = 2
输出：1


提示：

树中节点数目在范围 [2, 105] 内。
-109 <= Node.val <= 109
所有 Node.val 互不相同 。
p != q
p 和 q 均存在于给定的二叉树中。
 */
fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
    class Result(val node: TreeNode) : Exception()

    fun containsPq(root: TreeNode): Int {
        var current = 0
        if (root == p) current = current or 1
        if (root == q) current = current or 2
        root.left?.let {
            current = current or containsPq(it)
        }
        root.right?.let {
            current = current or containsPq(it)
        }
        if (current == 3) throw Result(root)
        return current
    }
    try {
        containsPq(root!!)
    } catch (e: Result) {
        return e.node
    }
    TODO("unreachable")
}

/*
199. 二叉树的右视图
已解答
中等
相关标签
premium lock icon
相关企业
给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。



示例 1：

输入：root = [1,2,3,null,5,null,4]

输出：[1,3,4]

解释：



示例 2：

输入：root = [1,2,3,4,null,null,null,5]

输出：[1,3,4,5]

解释：



示例 3：

输入：root = [1,null,3]

输出：[1,3]

示例 4：

输入：root = []

输出：[]



提示:

二叉树的节点个数的范围是 [0,100]
-100 <= Node.val <= 100
 */
fun rightSideView(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()
    fun iterate(node: TreeNode, depth: Int) {
        if (result.size < depth + 1) result.add(node.`val`)
        else result[depth] = node.`val`
        node.left?.let { iterate(it, depth + 1) }
        node.right?.let { iterate(it, depth + 1) }
    }
    iterate(root ?: return emptyList(), 0)
    return result
}

/*
637. 二叉树的层平均值
已解答
简单
相关标签
premium lock icon
相关企业
给定一个非空二叉树的根节点 root , 以数组的形式返回每一层节点的平均值。与实际答案相差 10-5 以内的答案可以被接受。



示例 1：



输入：root = [3,9,20,null,null,15,7]
输出：[3.00000,14.50000,11.00000]
解释：第 0 层的平均值为 3,第 1 层的平均值为 14.5,第 2 层的平均值为 11 。
因此返回 [3, 14.5, 11] 。
示例 2:



输入：root = [3,9,20,15,7]
输出：[3.00000,14.50000,11.00000]


提示：

树中节点数量在 [1, 104] 范围内
-231 <= Node.val <= 231 - 1
 */
fun averageOfLevels(root: TreeNode?): DoubleArray {
    if (root == null) return doubleArrayOf()
    return averageOfLevels(listOf(root))
}

fun averageOfLevels(nodes: List<TreeNode>): DoubleArray {
    var acc = 0.0
    val nextLayer = mutableListOf<TreeNode>()
    for (node in nodes) {
        acc += node.`val`
        node.left?.let { nextLayer.add(it) }
        node.right?.let { nextLayer.add(it) }
    }
    return if (nextLayer.isEmpty()) doubleArrayOf(acc / nodes.size)
    else doubleArrayOf(acc / nodes.size, *averageOfLevels(nextLayer))
}

/*
102. 二叉树的层序遍历
已解答
中等
相关标签
premium lock icon
相关企业
提示
给你二叉树的根节点 root ，返回其节点值的 层序遍历 。 （即逐层地，从左到右访问所有节点）。



示例 1：


输入：root = [3,9,20,null,null,15,7]
输出：[[3],[9,20],[15,7]]
示例 2：

输入：root = [1]
输出：[[1]]
示例 3：

输入：root = []
输出：[]


提示：

树中节点数目在范围 [0, 2000] 内
-1000 <= Node.val <= 1000
 */

fun levelOrder(root: TreeNode?): List<List<Int>> {
    if (root == null) return emptyList()
    return levelOrder(listOf(root))
}

fun levelOrder(layer: List<TreeNode>): List<List<Int>> {
    val currentLayer = mutableListOf<Int>()
    val nextLayer = mutableListOf<TreeNode>()
    for (node in layer) {
        currentLayer.add(node.`val`)
        node.left?.let { nextLayer.add(it) }
        node.right?.let { nextLayer.add(it) }
    }
    return if (nextLayer.isEmpty()) listOf(currentLayer)
    else listOf(currentLayer) + levelOrder(nextLayer)
}

/*
103. 二叉树的锯齿形层序遍历
已解答
中等
相关标签
premium lock icon
相关企业
给你二叉树的根节点 root ，返回其节点值的 锯齿形层序遍历 。（即先从左往右，再从右往左进行下一层遍历，以此类推，层与层之间交替进行）。



示例 1：


输入：root = [3,9,20,null,null,15,7]
输出：[[3],[20,9],[15,7]]
示例 2：

输入：root = [1]
输出：[[1]]
示例 3：

输入：root = []
输出：[]


提示：

树中节点数目在范围 [0, 2000] 内
-100 <= Node.val <= 100
 */

fun zigzagLevelOrder(root: TreeNode?): List<List<Int>> {
    val result = levelOrder(root)
    return result.mapIndexed { index, list ->
        if (index % 2 == 1) list.reversed()
        else list
    }
}

/*
530. 二叉搜索树的最小绝对差
已解答
简单
相关标签
premium lock icon
相关企业
给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。

差值是一个正数，其数值等于两值之差的绝对值。



示例 1：


输入：root = [4,2,6,1,3]
输出：1
示例 2：


输入：root = [1,0,48,null,null,12,49]
输出：1


提示：

树中节点的数目范围是 [2, 104]
0 <= Node.val <= 105


注意：本题与 783 https://leetcode-cn.com/problems/minimum-distance-between-bst-nodes/ 相同
 */
fun getMinimumDifference(root: TreeNode?): Int {
    if (root == null) return Int.MAX_VALUE
    var current = Int.MAX_VALUE
    fun least(root: TreeNode): Int {
        return root.left?.let { least(it) } ?: root.`val`
    }

    fun greatest(root: TreeNode): Int {
        return root.right?.let { greatest(it) } ?: root.`val`
    }
    root.left?.let {
        current = minOf(current, getMinimumDifference(it))
        current = minOf(current, root.`val` - greatest(it))
    }
    root.right?.let {
        current = minOf(current, getMinimumDifference(it))
        current = minOf(current, least(it) - root.`val`)
    }
    return current
}

/*
230. 二叉搜索树中第 K 小的元素
已解答
中等
相关标签
premium lock icon
相关企业
提示
给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（从 1 开始计数）。



示例 1：


输入：root = [3,1,4,null,2], k = 1
输出：1
示例 2：


输入：root = [5,3,6,2,4,null,null,1], k = 3
输出：3




提示：

树中的节点数为 n 。
1 <= k <= n <= 104
0 <= Node.val <= 104


进阶：如果二叉搜索树经常被修改（插入/删除操作）并且你需要频繁地查找第 k 小的值，你将如何优化算法？
 */
fun kthSmallest(root: TreeNode?, k: Int): Int {
    return root.asSequence().take(k).last()
}

fun TreeNode?.asSequence(): Sequence<Int> = sequence {
    suspend fun SequenceScope<Int>.iterate(root: TreeNode?) {
        if (root == null) return
        iterate(root.left)
        yield(root.`val`)
        iterate(root.right)
    }
    iterate(this@asSequence)
}

/*
98. 验证二叉搜索树
已解答
中等
相关标签
premium lock icon
相关企业
给你一个二叉树的根节点 root ，判断其是否是一个有效的二叉搜索树。

有效 二叉搜索树定义如下：

节点的左子树只包含 小于 当前节点的数。
节点的右子树只包含 大于 当前节点的数。
所有左子树和右子树自身必须也是二叉搜索树。


示例 1：


输入：root = [2,1,3]
输出：true
示例 2：


输入：root = [5,1,4,null,null,3,6]
输出：false
解释：根节点的值是 5 ，但是右子节点的值是 4 。


提示：

树中节点数目范围在[1, 104] 内
-231 <= Node.val <= 231 - 1
 */
fun isValidBST(root: TreeNode?): Boolean {
    try {
        validate(root!!, Long.MIN_VALUE, Long.MAX_VALUE)
        return true
    } catch (e: Exception) {
        return false
    }
}

fun validate(root: TreeNode, min: Long, max: Long) {
    require(root.`val` > min && root.`val` < max)
    root.left?.let { validate(it, min, root.`val`.toLong()) }
    root.right?.let { validate(it, root.`val`.toLong(), max)}
}