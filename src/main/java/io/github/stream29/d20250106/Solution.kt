package io.github.stream29.d20250106

/*
219. 存在重复元素 II
简单
相关标签
相关企业
给你一个整数数组 nums 和一个整数 k ，判断数组中是否存在两个 不同的索引 i 和 j ，满足 nums[i] == nums[j] 且 abs(i - j) <= k 。如果存在，返回 true ；否则，返回 false 。



示例 1：

输入：nums = [1,2,3,1], k = 3
输出：true
示例 2：

输入：nums = [1,0,1,1], k = 1
输出：true
示例 3：

输入：nums = [1,2,3,1,2,3], k = 2
输出：false




提示：

1 <= nums.length <= 105
-109 <= nums[i] <= 109
0 <= k <= 105
 */
fun containsNearbyDuplicate(nums: IntArray, k: Int): Boolean {
    val history = mutableMapOf<Int, Int>()
    fun add(num: Int) {
        history.compute(num) { _, v -> (v ?: 0) + 1 }
    }

    fun remove(num: Int) {
        history[num] = history[num]!! - 1
    }
    for (i in nums.indices) {
        if (i > k)
            remove(nums[i - k - 1])
        if ((history[nums[i]] ?: 0) > 0)
            return true
        add(nums[i])
    }
    return false
}

/*
128. 最长连续序列
中等
相关标签
相关企业
给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。

请你设计并实现时间复杂度为 O(n) 的算法解决此问题。



示例 1：

输入：nums = [100,4,200,1,3,2]
输出：4
解释：最长数字连续序列是 [1, 2, 3, 4]。它的长度为 4。
示例 2：

输入：nums = [0,3,7,2,5,8,4,6,0,1]
输出：9


提示：

0 <= nums.length <= 105
-109 <= nums[i] <= 109
 */

fun longestConsecutive(nums: IntArray): Int {
    val set = nums.toHashSet()
    var max = 0
    nums.forEach Outer@ { num->
        if(num-1 in set)
            return@Outer
        (num+1..<(num+max)).forEach {
            if(it !in set)
                return@Outer
        }
        while(num + max in set)
            max++
    }
    return max
}