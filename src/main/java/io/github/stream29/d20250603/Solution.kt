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