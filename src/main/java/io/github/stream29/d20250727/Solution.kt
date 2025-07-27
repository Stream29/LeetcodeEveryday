package io.github.stream29.d20250727

import java.util.*

/*
215. 数组中的第K个最大元素
已解答
中等
相关标签
premium lock icon
相关企业
给定整数数组 nums 和整数 k，请返回数组中第 k 个最大的元素。

请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。

你必须设计并实现时间复杂度为 O(n) 的算法解决此问题。



示例 1:

输入: [3,2,1,5,6,4], k = 2
输出: 5
示例 2:

输入: [3,2,3,1,2,4,5,5,6], k = 4
输出: 4


提示：

1 <= k <= nums.length <= 105
-104 <= nums[i] <= 104
 */
fun findKthLargest(nums: IntArray, k: Int): Int {
    fun Int.left(): Int = this * 2 + 1
    fun Int.right(): Int = this * 2 + 2
    fun Int.parent(): Int = (this - 1) / 2
    fun IntArray.swap(index1: Int, index2: Int) {
        val temp = this[index1]
        this[index1] = this[index2]
        this[index2] = temp
    }

    fun down(nums: IntArray, index: Int) {
        val current = nums[index]
        if (index.left() > nums.lastIndex)
            return
        val left = nums[index.left()]
        if (index.right() > nums.lastIndex) {
            if (left > current) {
                nums.swap(index, index.left())
                down(nums, index.left())
            }
            return
        }
        val right = nums[index.right()]
        if (current > left && current > right)
            return
        if (right > left) {
            nums.swap(index.right(), index)
            down(nums, index.right())
        } else {
            nums.swap(index.left(), index)
            down(nums, index.left())
        }
    }
    for (i in nums.lastIndex downTo 0)
        down(nums, i)
    repeat(k - 1) {
        nums[0] = Int.MIN_VALUE
        down(nums, 0)
    }
    return nums[0]
}

/*
502. IPO
已解答
困难
相关标签
premium lock icon
相关企业
假设 力扣（LeetCode）即将开始 IPO 。为了以更高的价格将股票卖给风险投资公司，力扣 希望在 IPO 之前开展一些项目以增加其资本。 由于资源有限，它只能在 IPO 之前完成最多 k 个不同的项目。帮助 力扣 设计完成最多 k 个不同项目后得到最大总资本的方式。

给你 n 个项目。对于每个项目 i ，它都有一个纯利润 profits[i] ，和启动该项目需要的最小资本 capital[i] 。

最初，你的资本为 w 。当你完成一个项目时，你将获得纯利润，且利润将被添加到你的总资本中。

总而言之，从给定项目中选择 最多 k 个不同项目的列表，以 最大化最终资本 ，并输出最终可获得的最多资本。

答案保证在 32 位有符号整数范围内。



示例 1：

输入：k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]
输出：4
解释：
由于你的初始资本为 0，你仅可以从 0 号项目开始。
在完成后，你将获得 1 的利润，你的总资本将变为 1。
此时你可以选择开始 1 号或 2 号项目。
由于你最多可以选择两个项目，所以你需要完成 2 号项目以获得最大的资本。
因此，输出最后最大化的资本，为 0 + 1 + 3 = 4。
示例 2：

输入：k = 3, w = 0, profits = [1,2,3], capital = [0,1,2]
输出：6


提示：

1 <= k <= 105
0 <= w <= 109
n == profits.length
n == capital.length
1 <= n <= 105
0 <= profits[i] <= 104
0 <= capital[i] <= 109
 */
fun findMaximizedCapital(k: Int, w: Int, profits: IntArray, capital: IntArray): Int {
    data class Project(val profit: Int, val capital: Int)

    val orderedByCapital = profits.asSequence()
        .zip(capital.asSequence())
        .map { (profit, capital) -> Project(profit, capital) }
        .toCollection(PriorityQueue(compareBy { it.capital }))
    val orderedByProfit = PriorityQueue<Project>(compareByDescending { it.profit })
    var currentCapital = w
    var availableProjectCount = k
    while (availableProjectCount > 0) {
        while (orderedByCapital.isNotEmpty() && orderedByCapital.peek().capital <= currentCapital) {
            orderedByProfit += orderedByCapital.poll()
        }
        if (orderedByProfit.isEmpty()) break
        val selectedProject = orderedByProfit.poll()
        availableProjectCount--
        currentCapital += selectedProject.profit
    }
    return currentCapital
}

/*
373. 查找和最小的 K 对数字
已解答
中等
相关标签
premium lock icon
相关企业
给定两个以 非递减顺序排列 的整数数组 nums1 和 nums2 , 以及一个整数 k 。

定义一对值 (u,v)，其中第一个元素来自 nums1，第二个元素来自 nums2 。

请找到和最小的 k 个数对 (u1,v1),  (u2,v2)  ...  (uk,vk) 。



示例 1:

输入: nums1 = [1,7,11], nums2 = [2,4,6], k = 3
输出: [1,2],[1,4],[1,6]
解释: 返回序列中的前 3 对数：
     [1,2],[1,4],[1,6],[7,2],[7,4],[11,2],[7,6],[11,4],[11,6]
示例 2:

输入: nums1 = [1,1,2], nums2 = [1,2,3], k = 2
输出: [1,1],[1,1]
解释: 返回序列中的前 2 对数：
     [1,1],[1,1],[1,2],[2,1],[1,2],[2,2],[1,3],[1,3],[2,3]


提示:

1 <= nums1.length, nums2.length <= 105
-109 <= nums1[i], nums2[i] <= 109
nums1 和 nums2 均为 升序排列
1 <= k <= 104
k <= nums1.length * nums2.length
 */
fun kSmallestPairs(nums1: IntArray, nums2: IntArray, k: Int): List<List<Int>> {
    class MutablePairRef(val index1: Int, var index2: Int) {
        val sum: Int
            get() = nums1[index1] + nums2[index2]

        fun move(): Boolean {
            if (index2 == nums2.lastIndex) return false
            index2++
            return true
        }

        fun toList(): List<Int> = listOf(nums1[index1], nums2[index2])
    }

    val pairsByValue = nums1.indices.asSequence()
        .map { MutablePairRef(it, 0) }
        .toCollection(PriorityQueue(compareBy { it.sum }))
    return buildList {
        repeat(k) {
            val pair = pairsByValue.poll()!!
            add(pair.toList())
            val hasNext = pair.move()
            if (hasNext)
                pairsByValue += pair
        }
    }
}