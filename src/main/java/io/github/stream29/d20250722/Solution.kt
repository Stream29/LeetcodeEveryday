package io.github.stream29.d20250722

import io.github.stream29.d20250115.ListNode
import io.github.stream29.d20250510.TreeNode
import java.util.*

/*
108. 将有序数组转换为二叉搜索树
已解答
简单
相关标签
premium lock icon
相关企业
给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 平衡 二叉搜索树。



示例 1：


输入：nums = [-10,-3,0,5,9]
输出：[0,-3,9,-10,null,5]
解释：[0,-10,5,null,-3,null,9] 也将被视为正确答案：

示例 2：


输入：nums = [1,3]
输出：[3,1]
解释：[1,null,3] 和 [3,1] 都是高度平衡二叉搜索树。


提示：

1 <= nums.length <= 104
-104 <= nums[i] <= 104
nums 按 严格递增 顺序排列
 */
fun sortedArrayToBST(nums: IntArray): TreeNode? {
    fun impl(data: IntArray, begin: Int, end: Int): TreeNode? {
        if (begin >= end) return null
        val mid = begin + (end - begin) / 2
        val node = TreeNode(data[mid])
        node.left = impl(data, begin, mid)
        node.right = impl(data, mid + 1, end)
        return node
    }
    return impl(nums, 0, nums.size)
}

/*
148. 排序链表
已解答
中等
相关标签
premium lock icon
相关企业
给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。



示例 1：


输入：head = [4,2,1,3]
输出：[1,2,3,4]
示例 2：


输入：head = [-1,5,3,4,0]
输出：[-1,0,3,4,5]
示例 3：

输入：head = []
输出：[]


提示：

链表中节点的数目在范围 [0, 5 * 104] 内
-105 <= Node.val <= 105


进阶：你可以在 O(n log n) 时间复杂度和常数级空间复杂度下，对链表进行排序吗？
 */
fun sortList(head: ListNode?): ListNode? {
    fun merge(a: ListNode?, b: ListNode?): ListNode? {
        if (a == null) return b
        if (b == null) return a
        if (a.`val` < b.`val`) {
            a.next = merge(a.next, b)
            return a
        } else {
            b.next = merge(a, b.next)
            return b
        }
    }

    fun impl(front: ListNode?): ListNode? {
        var slow = front ?: return front
        var fast = front.next ?: return front
        while (true) {
            fast = fast.next?.next ?: break
            slow = slow.next!!
        }
        val mid = slow.next!!
        slow.next = null
        val left = impl(front)
        val right = impl(mid)
        return merge(left, right)
    }
    return impl(head)
}

/*
427. 建立四叉树
已解答
中等
相关标签
premium lock icon
相关企业
给你一个 n * n 矩阵 grid ，矩阵由若干 0 和 1 组成。请你用四叉树表示该矩阵 grid 。

你需要返回能表示矩阵 grid 的 四叉树 的根结点。

四叉树数据结构中，每个内部节点只有四个子节点。此外，每个节点都有两个属性：

val：储存叶子结点所代表的区域的值。1 对应 True，0 对应 False。注意，当 isLeaf 为 False 时，你可以把 True 或者 False 赋值给节点，两种值都会被判题机制 接受 。
isLeaf: 当这个节点是一个叶子结点时为 True，如果它有 4 个子节点则为 False 。
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;
}
我们可以按以下步骤为二维区域构建四叉树：

如果当前网格的值相同（即，全为 0 或者全为 1），将 isLeaf 设为 True ，将 val 设为网格相应的值，并将四个子节点都设为 Null 然后停止。
如果当前网格的值不同，将 isLeaf 设为 False， 将 val 设为任意值，然后如下图所示，将当前网格划分为四个子网格。
使用适当的子网格递归每个子节点。


如果你想了解更多关于四叉树的内容，可以参考 wiki 。

四叉树格式：

你不需要阅读本节来解决这个问题。只有当你想了解输出格式时才会这样做。输出为使用层序遍历后四叉树的序列化形式，其中 null 表示路径终止符，其下面不存在节点。

它与二叉树的序列化非常相似。唯一的区别是节点以列表形式表示 [isLeaf, val] 。

如果 isLeaf 或者 val 的值为 True ，则表示它在列表 [isLeaf, val] 中的值为 1 ；如果 isLeaf 或者 val 的值为 False ，则表示值为 0 。



示例 1：



输入：grid = [[0,1],[1,0]]
输出：[[0,1],[1,0],[1,1],[1,1],[1,0]]
解释：此示例的解释如下：
请注意，在下面四叉树的图示中，0 表示 false，1 表示 True 。

示例 2：



输入：grid = [[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,1,1,1,1],[1,1,1,1,1,1,1,1],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0]]
输出：[[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]
解释：网格中的所有值都不相同。我们将网格划分为四个子网格。
topLeft，bottomLeft 和 bottomRight 均具有相同的值。
topRight 具有不同的值，因此我们将其再分为 4 个子网格，这样每个子网格都具有相同的值。
解释如下图所示：



提示：

n == grid.length == grid[i].length
n == 2x 其中 0 <= x <= 6
 */

class Node(var `val`: Boolean, var isLeaf: Boolean) {
    var topLeft: Node? = null
    var topRight: Node? = null
    var bottomLeft: Node? = null
    var bottomRight: Node? = null
}

fun construct(grid: Array<IntArray>): Node {
    class GridSlice(val data: Array<IntArray>, val deltaY: Int, val deltaX: Int, val size: Int) {
        operator fun get(y: Int, x: Int): Boolean = data[y + deltaY][x + deltaX] != 0
        fun delta(y: Int, x: Int, size: Int): GridSlice = GridSlice(data, y + deltaY, x + deltaX, size)
    }

    fun impl(slice: GridSlice): Node {
        if (slice.size == 1) return Node(slice[0, 0], true)
        val topLeft = impl(slice.delta(0, 0, slice.size / 2))
        val topRight = impl(slice.delta(0, slice.size / 2, slice.size / 2))
        val bottomLeft = impl(slice.delta(slice.size / 2, 0, slice.size / 2))
        val bottomRight = impl(slice.delta(slice.size / 2, slice.size / 2, slice.size / 2))
        if (
            topLeft.`val` == topRight.`val` &&
            topLeft.`val` == bottomLeft.`val` &&
            topLeft.`val` == bottomRight.`val`
            && topLeft.isLeaf
            && topRight.isLeaf
            && bottomLeft.isLeaf
            && bottomRight.isLeaf
        ) {
            return Node(topLeft.`val`, true)
        }
        return Node(false, false).also {
            it.topLeft = topLeft
            it.topRight = topRight
            it.bottomLeft = bottomLeft
            it.bottomRight = bottomRight
        }
    }
    return impl(GridSlice(grid, 0, 0, grid.size))
}

/*
23. 合并 K 个升序链表
已解答
困难
相关标签
premium lock icon
相关企业
给你一个链表数组，每个链表都已经按升序排列。

请你将所有链表合并到一个升序链表中，返回合并后的链表。



示例 1：

输入：lists = [[1,4,5],[1,3,4],[2,6]]
输出：[1,1,2,3,4,4,5,6]
解释：链表数组如下：
[
  1->4->5,
  1->3->4,
  2->6
]
将它们合并到一个有序链表中得到。
1->1->2->3->4->4->5->6
示例 2：

输入：lists = []
输出：[]
示例 3：

输入：lists = [[]]
输出：[]


提示：

k == lists.length
0 <= k <= 10^4
0 <= lists[i].length <= 500
-10^4 <= lists[i][j] <= 10^4
lists[i] 按 升序 排列
lists[i].length 的总和不超过 10^4
面试中遇到过这道题?
1/5
 */
fun mergeKLists(lists: Array<ListNode?>): ListNode? {
    val fronts = PriorityQueue<ListNode>(Comparator.comparingInt { it.`val` }).apply { addAll(lists.filterNotNull()) }
    val holder = ListNode(114514)
    var back = holder
    while (fronts.isNotEmpty()) {
        val front = fronts.poll()
        back.next = front
        back = front
        if (front.next != null) {
            fronts.add(front.next)
            front.next = null
        }
    }
    return holder.next
}

/*
53. 最大子数组和
已解答
中等
相关标签
premium lock icon
相关企业
给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。

子数组是数组中的一个连续部分。



示例 1：

输入：nums = [-2,1,-3,4,-1,2,1,-5,4]
输出：6
解释：连续子数组 [4,-1,2,1] 的和最大，为 6 。
示例 2：

输入：nums = [1]
输出：1
示例 3：

输入：nums = [5,4,-1,7,8]
输出：23


提示：

1 <= nums.length <= 105
-104 <= nums[i] <= 104


进阶：如果你已经实现复杂度为 O(n) 的解法，尝试使用更为精妙的 分治法 求解。
 */
fun maxSubArray0(nums: IntArray): Int {
    val dp = IntArray(nums.size)
    var currentMax = nums[0]
    var max = nums[0]
    for (i in 1..<nums.size) {
        currentMax = maxOf(currentMax + nums[i], nums[i])
        max = maxOf(max, currentMax)
    }
    return max
}

fun maxSubArray1(nums: IntArray): Int {
    data class Node(
        val begin: Int,
        val end: Int,
        val sum: Int,
        val lMaxSum: Int,
        val rMaxSum: Int,
        val maxSum: Int,
        val left: Node?,
        val right: Node?
    )

    fun buildTree(begin: Int, end: Int): Node {
        if (begin + 1 == end)
            return Node(begin, end, nums[begin], nums[begin], nums[begin], nums[begin], null, null)
        val mid = (begin + end) / 2
        val left = buildTree(begin, mid)
        val right = buildTree(mid, end)
        return Node(
            begin,
            end,
            left.sum + right.sum,
            maxOf(left.lMaxSum, left.sum + right.lMaxSum),
            maxOf(right.rMaxSum, left.rMaxSum + right.sum),
            maxOf(left.maxSum, right.maxSum, left.rMaxSum + right.lMaxSum),
            left,
            right
        )
    }
    return buildTree(0, nums.size).maxSum
}

/*
918. 环形子数组的最大和
已解答
中等
相关标签
premium lock icon
相关企业
提示
给定一个长度为 n 的环形整数数组 nums ，返回 nums 的非空 子数组 的最大可能和 。

环形数组 意味着数组的末端将会与开头相连呈环状。形式上， nums[i] 的下一个元素是 nums[(i + 1) % n] ， nums[i] 的前一个元素是 nums[(i - 1 + n) % n] 。

子数组 最多只能包含固定缓冲区 nums 中的每个元素一次。形式上，对于子数组 nums[i], nums[i + 1], ..., nums[j] ，不存在 i <= k1, k2 <= j 其中 k1 % n == k2 % n 。



示例 1：

输入：nums = [1,-2,3,-2]
输出：3
解释：从子数组 [3] 得到最大和 3
示例 2：

输入：nums = [5,-3,5]
输出：10
解释：从子数组 [5,5] 得到最大和 5 + 5 = 10
示例 3：

输入：nums = [3,-2,2,-3]
输出：3
解释：从子数组 [3] 和 [3,-2,2] 都可以得到最大和 3


提示：

n == nums.length
1 <= n <= 3 * 104
-3 * 104 <= nums[i] <= 3 * 104​​​​​​​
 */
fun maxSubarraySumCircular(nums: IntArray): Int {
    if (nums.size == 1) return nums[0]
    var maxSum = nums[0]
    val priorityQueue = PriorityQueue<Pair<Int, Int>>(Comparator.comparingInt { it.first })
    priorityQueue.add(Pair(nums[0], 0))
    for ((index, value) in (0..nums.size * 2).map { nums[it % nums.size] }.runningFold(0, Int::plus).withIndex().drop(2)) {
        while (priorityQueue.peek().second < index - nums.size) priorityQueue.poll()
        maxSum = maxOf(maxSum, value - priorityQueue.peek().first)
        priorityQueue.add(Pair(value, index))
    }
    return maxSum
}