package io.github.stream29.d20250725

/*
162. 寻找峰值
已解答
中等
相关标签
premium lock icon
相关企业
峰值元素是指其值严格大于左右相邻值的元素。

给你一个整数数组 nums，找到峰值元素并返回其索引。数组可能包含多个峰值，在这种情况下，返回 任何一个峰值 所在位置即可。

你可以假设 nums[-1] = nums[n] = -∞ 。

你必须实现时间复杂度为 O(log n) 的算法来解决此问题。



示例 1：

输入：nums = [1,2,3,1]
输出：2
解释：3 是峰值元素，你的函数应该返回其索引 2。
示例 2：

输入：nums = [1,2,1,3,5,6,4]
输出：1 或 5
解释：你的函数可以返回索引 1，其峰值元素为 2；
     或者返回索引 5， 其峰值元素为 6。


提示：

1 <= nums.length <= 1000
-231 <= nums[i] <= 231 - 1
对于所有有效的 i 都有 nums[i] != nums[i + 1]
 */
fun findPeakElement(nums: IntArray): Int {
    fun impl(nums: IntArray, begin: Int, end: Int): Int {
        if (begin + 10 > end) return (begin..<end).maxBy { nums[it] }
        val left = (begin * 2 + end) / 3
        val right = (begin + end * 2) / 3
        return if (nums[left] > nums[right]) impl(nums, begin, right) else impl(nums, left, end)
    }
    return impl(nums, 0, nums.size)
}

/*
33. 搜索旋转排序数组
已解答
中等
相关标签
premium lock icon
相关企业
整数数组 nums 按升序排列，数组中的值 互不相同 。

在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 旋转，使数组变为 [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。例如， [0,1,2,4,5,6,7] 在下标 3 处经旋转后可能变为 [4,5,6,7,0,1,2] 。

给你 旋转后 的数组 nums 和一个整数 target ，如果 nums 中存在这个目标值 target ，则返回它的下标，否则返回 -1 。

你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。



示例 1：

输入：nums = [4,5,6,7,0,1,2], target = 0
输出：4
示例 2：

输入：nums = [4,5,6,7,0,1,2], target = 3
输出：-1
示例 3：

输入：nums = [1], target = 0
输出：-1


提示：

1 <= nums.length <= 5000
-104 <= nums[i] <= 104
nums 中的每个值都 独一无二
题目数据保证 nums 在预先未知的某个下标上进行了旋转
-104 <= target <= 104
 */
fun search(nums: IntArray, target: Int): Int {
    fun findMaxIndex(nums: IntArray, begin: Int, end: Int): Int {
        val mid = (begin + end) / 2
        return when {
            begin + 1 == end -> begin
            nums[mid] > nums[begin] -> findMaxIndex(nums, mid, end)
            else -> findMaxIndex(nums, begin, mid)
        }
    }

    val maxIndex = findMaxIndex(nums, 0, nums.size)
    val lResult = nums.binarySearch(target, 0, maxIndex + 1)
    if (lResult >= 0) return lResult
    val rResult = nums.binarySearch(target, maxIndex + 1, nums.size)
    if (rResult >= 0) return rResult
    return -1
}

/*
34. 在排序数组中查找元素的第一个和最后一个位置
已解答
中等
相关标签
premium lock icon
相关企业
给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。

如果数组中不存在目标值 target，返回 [-1, -1]。

你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。



示例 1：

输入：nums = [5,7,7,8,8,10], target = 8
输出：[3,4]
示例 2：

输入：nums = [5,7,7,8,8,10], target = 6
输出：[-1,-1]
示例 3：

输入：nums = [], target = 0
输出：[-1,-1]


提示：

0 <= nums.length <= 105
-109 <= nums[i] <= 109
nums 是一个非递减数组
-109 <= target <= 109
 */
fun searchRange(nums: IntArray, target: Int): IntArray {
    fun impl(nums: IntArray, begin: Int, end: Int, target: Int): Pair<Int, Int> {
        val mid = (begin + end) / 2
        return when {
            begin == end -> begin to end
            nums[begin] == target && nums[end - 1] == target -> begin to end
            nums[mid] == target -> impl(nums, begin, mid, target).first to impl(nums, mid, end, target).second
            nums[mid] > target -> impl(nums, begin, mid, target)
            else -> impl(nums, mid + 1, end, target)
        }
    }
    val (begin, end) = impl(nums, 0, nums.size, target)
    if (begin == end) return intArrayOf(-1, -1)
    return intArrayOf(begin, end - 1)
}

/*
153. 寻找旋转排序数组中的最小值
已解答
中等
相关标签
premium lock icon
相关企业
提示
已知一个长度为 n 的数组，预先按照升序排列，经由 1 到 n 次 旋转 后，得到输入数组。例如，原数组 nums = [0,1,2,4,5,6,7] 在变化后可能得到：
若旋转 4 次，则可以得到 [4,5,6,7,0,1,2]
若旋转 7 次，则可以得到 [0,1,2,4,5,6,7]
注意，数组 [a[0], a[1], a[2], ..., a[n-1]] 旋转一次 的结果为数组 [a[n-1], a[0], a[1], a[2], ..., a[n-2]] 。

给你一个元素值 互不相同 的数组 nums ，它原来是一个升序排列的数组，并按上述情形进行了多次旋转。请你找出并返回数组中的 最小元素 。

你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。



示例 1：

输入：nums = [3,4,5,1,2]
输出：1
解释：原数组为 [1,2,3,4,5] ，旋转 3 次得到输入数组。
示例 2：

输入：nums = [4,5,6,7,0,1,2]
输出：0
解释：原数组为 [0,1,2,4,5,6,7] ，旋转 4 次得到输入数组。
示例 3：

输入：nums = [11,13,15,17]
输出：11
解释：原数组为 [11,13,15,17] ，旋转 4 次得到输入数组。


提示：

n == nums.length
1 <= n <= 5000
-5000 <= nums[i] <= 5000
nums 中的所有整数 互不相同
nums 原来是一个升序排序的数组，并进行了 1 至 n 次旋转
 */
fun findMin(nums: IntArray): Int {
    fun impl(nums: IntArray, begin: Int, end: Int): Int {
        val mid = (begin + end) / 2
        return when {
            begin + 1 == end -> nums[begin]
            nums[begin] < nums[end - 1] -> nums[begin]
            nums[mid] > nums[begin] -> impl(nums, mid, end)
            else -> impl(nums, begin + 1, mid + 1)
        }
    }
    return impl(nums, 0, nums.size)
}

/*
4. 寻找两个正序数组的中位数
已解答
困难
相关标签
premium lock icon
相关企业
给定两个大小分别为 m 和 n 的正序（从小到大）数组 nums1 和 nums2。请你找出并返回这两个正序数组的 中位数 。

算法的时间复杂度应该为 O(log (m+n)) 。



示例 1：

输入：nums1 = [1,3], nums2 = [2]
输出：2.00000
解释：合并数组 = [1,2,3] ，中位数 2
示例 2：

输入：nums1 = [1,2], nums2 = [3,4]
输出：2.50000
解释：合并数组 = [1,2,3,4] ，中位数 (2 + 3) / 2 = 2.5




提示：

nums1.length == m
nums2.length == n
0 <= m <= 1000
0 <= n <= 1000
1 <= m + n <= 2000
-106 <= nums1[i], nums2[i] <= 106
 */
fun findMedianSortedArrays(nums1: IntArray, nums2: IntArray): Double {
    fun IntArray.median(): Double {
        if (isEmpty()) return 0.0
        if (size % 2 == 0) return (this[size / 2] + this[size / 2 - 1]) / 2.0
        return this[size / 2].toDouble()
    }
    if (nums1.isEmpty()) return nums2.median()
    if (nums2.isEmpty()) return nums1.median()
    if (nums1.last() <= nums2.first()) return (nums1 + nums2).median()
    if (nums2.last() <= nums1.first()) return (nums2 + nums1).median()
    if (nums1.first() > nums2.first()) return findMedianSortedArrays(nums2, nums1)
    val totalSize = nums1.size + nums2.size
    val leftSize = totalSize / 2
    var nums1LeftEndBegin = maxOf(0, leftSize - nums2.size)
    var nums1LeftEndEnd = minOf(nums1.size + 1, leftSize + 1)
    while (nums1LeftEndBegin + 1 < nums1LeftEndEnd) {
        val nums1LeftEnd = (nums1LeftEndBegin + nums1LeftEndEnd) / 2
        val nums2LeftEnd = leftSize - nums1LeftEnd
        val nums1LeftBack = nums1[nums1LeftEnd - 1]
        val predicate = when {
            nums2LeftEnd == 0 -> nums1LeftBack <= nums2[0]
            else -> nums1LeftBack <= nums2[nums2LeftEnd]
        }
        if (predicate) nums1LeftEndBegin = nums1LeftEnd
        else nums1LeftEndEnd = nums1LeftEnd
    }
    val nums1LeftEnd = nums1LeftEndBegin
    val nums2LeftEnd = leftSize - nums1LeftEndBegin
    if (totalSize % 2 == 1)
        return minOf(
            nums1.getOrNull(nums1LeftEnd) ?: nums2[nums2LeftEnd + 1],
            nums2.getOrNull(nums2LeftEnd) ?: nums1[nums1LeftEnd + 1]
        ).toDouble()
    return intArrayOf(
        nums1.getOrNull(nums1LeftEnd - 1) ?: nums2[nums2LeftEnd - 2],
        nums2.getOrNull(nums2LeftEnd - 1) ?: nums1[nums1LeftEnd - 2],
        nums1.getOrNull(nums1LeftEnd) ?: nums2[nums2LeftEnd + 1],
        nums2.getOrNull(nums2LeftEnd) ?: nums1[nums1LeftEnd + 1]
    ).apply { sort() }.median()
}