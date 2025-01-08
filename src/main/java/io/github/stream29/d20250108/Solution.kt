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

/*
57. 插入区间
中等
相关标签
相关企业
提示
给你一个 无重叠的 ，按照区间起始端点排序的区间列表 intervals，其中 intervals[i] = [starti, endi] 表示第 i 个区间的开始和结束，并且 intervals 按照 starti 升序排列。同样给定一个区间 newInterval = [start, end] 表示另一个区间的开始和结束。

在 intervals 中插入区间 newInterval，使得 intervals 依然按照 starti 升序排列，且区间之间不重叠（如果有必要的话，可以合并区间）。

返回插入之后的 intervals。

注意 你不需要原地修改 intervals。你可以创建一个新数组然后返回它。



示例 1：

输入：intervals = [[1,3],[6,9]], newInterval = [2,5]
输出：[[1,5],[6,9]]
示例 2：

输入：intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
输出：[[1,2],[3,10],[12,16]]
解释：这是因为新的区间 [4,8] 与 [3,5],[6,7],[8,10] 重叠。


提示：

0 <= intervals.length <= 104
intervals[i].length == 2
0 <= starti <= endi <= 105
intervals 根据 starti 按 升序 排列
newInterval.length == 2
0 <= start <= end <= 105
 */

fun insert(intervals: Array<IntArray>, newInterval: IntArray): Array<IntArray> {
    if (intervals.isEmpty()) return arrayOf(newInterval)

    val binarySearchIndex = intervals.binarySearch(newInterval, compareBy { it[0] })
    val targetIndex = if (binarySearchIndex < 0) -binarySearchIndex - 1 else binarySearchIndex + 1
    val result = ArrayList<IntArray>()
    for (i in 0..<targetIndex) {
        result.add(intervals[i])
    }
    sequence {
        yield(newInterval)
        for (i in targetIndex.coerceAtLeast(0) until intervals.size) {
            yield(intervals[i])
        }
    }.forEach { interval ->
        val last = result.lastOrNull() ?: run {
            result.add(interval)
            return@forEach
        }
        if (last[1] >= interval[0]) {
            last[1] = kotlin.math.max(last[1], interval[1])
        } else {
            result.add(interval)
        }
    }
    return result.toTypedArray()
}