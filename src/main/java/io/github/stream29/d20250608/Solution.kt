package io.github.stream29.d20250608

import io.github.stream29.d20250510.TreeNode

/*
106. 从中序与后序遍历序列构造二叉树
已解答
中等
相关标签
premium lock icon
相关企业
给定两个整数数组 inorder 和 postorder ，其中 inorder 是二叉树的中序遍历， postorder 是同一棵树的后序遍历，请你构造并返回这颗 二叉树 。



示例 1:


输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
输出：[3,9,20,null,null,15,7]
示例 2:

输入：inorder = [-1], postorder = [-1]
输出：[-1]


提示:

1 <= inorder.length <= 3000
postorder.length == inorder.length
-3000 <= inorder[i], postorder[i] <= 3000
inorder 和 postorder 都由 不同 的值组成
postorder 中每一个值都在 inorder 中
inorder 保证是树的中序遍历
postorder 保证是树的后序遍历
 */
fun buildTree(inorder: IntArray, postorder: IntArray): TreeNode? {
    val size = inorder.size
    if (size == 0) return null
    val rootValue = postorder[size - 1]
    val root = TreeNode(rootValue)
    val rootIndex = inorder.indexOf(rootValue)
    root.left = buildTree(inorder.sliceArray(0 until rootIndex), postorder.sliceArray(0 until rootIndex))
    root.right = buildTree(inorder.sliceArray(rootIndex + 1 until size), postorder.sliceArray(rootIndex until size - 1))
    return root
}