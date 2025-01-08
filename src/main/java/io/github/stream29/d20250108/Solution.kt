package io.github.stream29.d20250108

/*
56. 合并区间
中等
相关标签
相关企业
以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。



示例 1：

输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
输出：[[1,6],[8,10],[15,18]]
解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
示例 2：

输入：intervals = [[1,4],[4,5]]
输出：[[1,5]]
解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。


提示：

1 <= intervals.length <= 104
intervals[i].length == 2
0 <= starti <= endi <= 104
 */

fun merge(intervals: Array<IntArray>): Array<IntArray> {
    intervals.sortBy { it[0] }
    val result = ArrayList<IntArray>()
    intervals.forEach { interval ->
        result.lastOrNull()?.let {
            if (it[0] == interval[0]) {
                it[1] = kotlin.math.max(it[1], interval[1])
                return@forEach
            }
            if (it[1] >= interval[0]) {
                it[1] = kotlin.math.max(it[1], interval[1])
                return@forEach
            }
        }
        result.add(interval)
    }
    return result.toTypedArray()
}