package io.github.stream29.d20250603

import io.github.stream29.d20250510.TreeNode

/*
226. 翻转二叉树
已解答
简单
相关标签
premium lock icon
相关企业
给你一棵二叉树的根节点 root ，翻转这棵二叉树，并返回其根节点。



示例 1：



输入：root = [4,2,7,1,3,6,9]
输出：[4,7,2,9,6,3,1]
示例 2：



输入：root = [2,1,3]
输出：[2,3,1]
示例 3：

输入：root = []
输出：[]


提示：

树中节点数目范围在 [0, 100] 内
-100 <= Node.val <= 100
 */
fun invertTree(root: TreeNode?): TreeNode? {
    root ?: return null
    val (left, right) = root.left to root.right
    root.left = invertTree(right)
    root.right = invertTree(left)
    return root
}

/*
101. 对称二叉树
已解答
简单
相关标签
premium lock icon
相关企业
给你一个二叉树的根节点 root ， 检查它是否轴对称。



示例 1：


输入：root = [1,2,2,3,4,4,3]
输出：true
示例 2：


输入：root = [1,2,2,null,3,null,3]
输出：false


提示：

树中节点数目在范围 [1, 1000] 内
-100 <= Node.val <= 100


进阶：你可以运用递归和迭代两种方法解决这个问题吗？
 */

fun isSymmetric(root: TreeNode?): Boolean {
    return when {
        root == null -> true
        root.left == null && root.right == null -> true
        root.left == null || root.right == null -> false
        root.left?.`val` != root.right?.`val` -> false
        else -> isSymmetric(
            TreeNode(0).apply {
                left = root.left?.left
                right = root.right?.right
            }
        ) && isSymmetric(
            TreeNode(0).apply {
                left = root.left?.right
                right = root.right?.left
            },
        )
    }
}

fun isSymmetric(left: TreeNode?, right: TreeNode?): Boolean =
    when {
        left == null && right == null -> true
        left == null || right == null -> false
        left.`val` != right.`val` -> false
        else -> isSymmetric(left.left, right.right) && isSymmetric(left.right, right.left)
    }

/*
105. 从前序与中序遍历序列构造二叉树
已解答
中等
相关标签
premium lock icon
相关企业
给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历， inorder 是同一棵树的中序遍历，请构造二叉树并返回其根节点。



示例 1:


输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
输出: [3,9,20,null,null,15,7]
示例 2:

输入: preorder = [-1], inorder = [-1]
输出: [-1]


提示:

1 <= preorder.length <= 3000
inorder.length == preorder.length
-3000 <= preorder[i], inorder[i] <= 3000
preorder 和 inorder 均 无重复 元素
inorder 均出现在 preorder
preorder 保证 为二叉树的前序遍历序列
inorder 保证 为二叉树的中序遍历序列
 */

interface Slice<T> : Iterable<T> {
    operator fun get(range: IntRange): Slice<T>
    operator fun get(index: Int): T
    val size: Int
}

data class SliceImpl<T>(
    val delegate: List<T>,
    val begin: Int,
    val end: Int
) : Slice<T> {
    override fun get(range: IntRange): Slice<T> = SliceImpl(delegate, begin + range.start, begin + range.endInclusive + 1)
    override val size: Int get() = end - begin
    override fun iterator(): Iterator<T> = delegate.asSequence().drop(begin).take(size).iterator()
    override fun get(index: Int): T = delegate[begin + index]
    override fun toString(): String = toList().toString()
}

fun <T> List<T>.asSlice(begin: Int = 0, end: Int = size): Slice<T> = SliceImpl(this, begin, end)

fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode? =
    buildTree(preorder.toList().asSlice(), inorder.toList().asSlice())

fun buildTree(preorder: Slice<Int>, inorder: Slice<Int>): TreeNode? {
    val size = preorder.size
    if (size == 0) return null
    val rootValue = preorder[0]
    val rootIndex = inorder.indexOf(rootValue)
    val leftInorder = inorder[0..<rootIndex]
    val rightInorder = inorder[rootIndex + 1..<size]
    val leftPreorder = preorder[1..<leftInorder.size + 1]
    val rightPreorder = preorder[size - rightInorder.size..<size]
    return TreeNode(rootValue).apply {
        left = buildTree(leftPreorder, leftInorder)
        right = buildTree(rightPreorder, rightInorder)
    }
}