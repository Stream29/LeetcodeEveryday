package io.github.stream29.d20250723

/*
35. 搜索插入位置
已解答
简单
相关标签
premium lock icon
相关企业
给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。

请必须使用时间复杂度为 O(log n) 的算法。



示例 1:

输入: nums = [1,3,5,6], target = 5
输出: 2
示例 2:

输入: nums = [1,3,5,6], target = 2
输出: 1
示例 3:

输入: nums = [1,3,5,6], target = 7
输出: 4


提示:

1 <= nums.length <= 104
-104 <= nums[i] <= 104
nums 为 无重复元素 的 升序 排列数组
-104 <= target <= 104
 */
fun searchInsert(nums: IntArray, target: Int): Int {
    var lowerBound = 0
    var upperBound = nums.size
    while (lowerBound < upperBound) {
        val mid = (lowerBound + upperBound) / 2
        if (nums[mid] < target) {
            lowerBound = mid + 1
        } else {
            upperBound = mid
        }
    }
    return lowerBound
}

/*
74. 搜索二维矩阵
已解答
中等
相关标签
premium lock icon
相关企业
给你一个满足下述两条属性的 m x n 整数矩阵：

每行中的整数从左到右按非严格递增顺序排列。
每行的第一个整数大于前一行的最后一个整数。
给你一个整数 target ，如果 target 在矩阵中，返回 true ；否则，返回 false 。



示例 1：


输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
输出：true
示例 2：


输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
输出：false


提示：

m == matrix.length
n == matrix[i].length
1 <= m, n <= 100
-104 <= matrix[i][j], target <= 104
 */
fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
    class FlattenMatrix(val matrix: Array<IntArray>) {
        val maxY = matrix.size
        val maxX = if (maxY > 0) matrix[0].size else 0
        operator fun get(index: Int) = matrix[index / maxX][index % maxX]
        val size = maxY * maxX
    }

    val flattenMatrix = FlattenMatrix(matrix)
    fun impl(flattenMatrix: FlattenMatrix, begin: Int, end: Int, target: Int): Pair<Int, Int> {
        val mid = (begin + end) / 2
        return when {
            begin == end -> begin to end
            flattenMatrix[mid] < target -> impl(flattenMatrix, mid + 1, end, target)
            flattenMatrix[mid] > target -> impl(flattenMatrix, begin, mid, target)
            else -> impl(flattenMatrix, begin, mid, target).first to impl(flattenMatrix, mid + 1, end, target).second
        }
    }

    val result = impl(flattenMatrix, 0, flattenMatrix.size, target)
    return result.first != result.second
}