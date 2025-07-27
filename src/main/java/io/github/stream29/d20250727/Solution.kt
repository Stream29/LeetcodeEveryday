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

/*
295. 数据流的中位数
已解答
困难
相关标签
premium lock icon
相关企业
中位数是有序整数列表中的中间值。如果列表的大小是偶数，则没有中间值，中位数是两个中间值的平均值。

例如 arr = [2,3,4] 的中位数是 3 。
例如 arr = [2,3] 的中位数是 (2 + 3) / 2 = 2.5 。
实现 MedianFinder 类:

MedianFinder() 初始化 MedianFinder 对象。

void addNum(int num) 将数据流中的整数 num 添加到数据结构中。

double findMedian() 返回到目前为止所有元素的中位数。与实际答案相差 10-5 以内的答案将被接受。

示例 1：

输入
["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
[[], [1], [2], [], [3], []]
输出
[null, null, null, 1.5, null, 2.0]

解释
MedianFinder medianFinder = new MedianFinder();
medianFinder.addNum(1);    // arr = [1]
medianFinder.addNum(2);    // arr = [1, 2]
medianFinder.findMedian(); // 返回 1.5 ((1 + 2) / 2)
medianFinder.addNum(3);    // arr[1, 2, 3]
medianFinder.findMedian(); // return 2.0
提示:

-105 <= num <= 105
在调用 findMedian 之前，数据结构中至少有一个元素
最多 5 * 104 次调用 addNum 和 findMedian
 */
class MedianFinder() {
    val less = PriorityQueue<Int>(compareByDescending { it })
    val greater = PriorityQueue<Int>(compareBy { it })
    fun addNum(num: Int) {
        val target = when {
            less.isEmpty() -> less
            num < less.peek() -> less
            else -> greater
        }
        target.add(num)
        if (less.size > greater.size + 1)
            greater.add(less.poll())
        if (greater.size > less.size + 1)
            less.add(greater.poll())
    }

    fun findMedian(): Double {
        val size = less.size + greater.size
        return if (size % 2 == 0)
            (less.peek() + greater.peek()) / 2.0
        else {
            val from = if (less.size < greater.size) greater else less
            from.peek().toDouble()
        }
    }
}

/*
67. 二进制求和
已解答
简单
相关标签
premium lock icon
相关企业
给你两个二进制字符串 a 和 b ，以二进制字符串的形式返回它们的和。



示例 1：

输入:a = "11", b = "1"
输出："100"
示例 2：

输入：a = "1010", b = "1011"
输出："10101"


提示：

1 <= a.length, b.length <= 104
a 和 b 仅由字符 '0' 或 '1' 组成
字符串如果不是 "0" ，就不含前导零
 */
fun addBinary(a: String, b: String): String {
    return (a.toBigInteger(2) + b.toBigInteger(2)).toString(2)
}

/*
190. 颠倒二进制位
已解答
简单
相关标签
premium lock icon
相关企业
颠倒给定的 32 位无符号整数的二进制位。

提示：

请注意，在某些语言（如 Java）中，没有无符号整数类型。在这种情况下，输入和输出都将被指定为有符号整数类型，并且不应影响您的实现，因为无论整数是有符号的还是无符号的，其内部的二进制表示形式都是相同的。
在 Java 中，编译器使用二进制补码记法来表示有符号整数。因此，在 示例 2 中，输入表示有符号整数 -3，输出表示有符号整数 -1073741825。


示例 1：

输入：n = 43261596

输出：964176192

解释：

整数	二进制
43261596	00000010100101000001111010011100
964176192	00111001011110000010100101000000
示例 2：

输入：n = 2147483644

输出：1073741822

解释：

整数	二进制
2147483644	01111111111111111111111111111100
1073741822	00111111111111111111111111111110


提示：

0 <= n <= 231 - 2
n 为偶数


进阶: 如果多次调用这个函数，你将如何优化你的算法？
 */
fun reverseBits(n: Int): Int {
    var result = 0
    repeat(32) { i ->
        result = result.or(n.ushr(i).and(1).shl(31 - i))
    }
    return result
}

/*
191. 位1的个数
已解答
简单
相关标签
premium lock icon
相关企业
给定一个正整数 n，编写一个函数，获取一个正整数的二进制形式并返回其二进制表达式中 设置位 的个数（也被称为汉明重量）。



示例 1：

输入：n = 11
输出：3
解释：输入的二进制串 1011 中，共有 3 个设置位。
示例 2：

输入：n = 128
输出：1
解释：输入的二进制串 10000000 中，共有 1 个设置位。
示例 3：

输入：n = 2147483645
输出：30
解释：输入的二进制串 1111111111111111111111111111101 中，共有 30 个设置位。


提示：

1 <= n <= 231 - 1


进阶：

如果多次调用这个函数，你将如何优化你的算法？
 */
fun hammingWeight(n: Int): Int {
    return n.countOneBits()
}

/*
136. 只出现一次的数字
已解答
简单
相关标签
premium lock icon
相关企业
提示
给你一个 非空 整数数组 nums ，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。

你必须设计并实现线性时间复杂度的算法来解决此问题，且该算法只使用常量额外空间。



示例 1 ：

输入：nums = [2,2,1]

输出：1

示例 2 ：

输入：nums = [4,1,2,1,2]

输出：4

示例 3 ：

输入：nums = [1]

输出：1



提示：

1 <= nums.length <= 3 * 104
-3 * 104 <= nums[i] <= 3 * 104
除了某个元素只出现一次以外，其余每个元素均出现两次。
 */
fun singleNumber(nums: IntArray): Int {
    var result = 0
    nums.forEach { result = result xor it }
    return result
}

/*
137. 只出现一次的数字 II
已解答
中等
相关标签
premium lock icon
相关企业
给你一个整数数组 nums ，除某个元素仅出现 一次 外，其余每个元素都恰出现 三次 。请你找出并返回那个只出现了一次的元素。

你必须设计并实现线性时间复杂度的算法且使用常数级空间来解决此问题。



示例 1：

输入：nums = [2,2,3,2]
输出：3
示例 2：

输入：nums = [0,1,0,1,0,1,99]
输出：99


提示：

1 <= nums.length <= 3 * 104
-231 <= nums[i] <= 231 - 1
nums 中，除某个元素仅出现 一次 外，其余每个元素都恰出现 三次
 */
fun singleNumber2(nums: IntArray): Int {
    var base0 = 0
    var base1 = 0
    nums.forEach { num ->
        val shift = num and base0
        base0 = base0 xor num
        base1 = base1 xor shift
        val limit = base0 and base1
        base0 = base0 and limit.inv()
        base1 = base1 and limit.inv()
    }
    return base0
}

/*

代码
测试用例
测试用例
测试结果
201. 数字范围按位与
已解答
中等
相关标签
premium lock icon
相关企业
给你两个整数 left 和 right ，表示区间 [left, right] ，返回此区间内所有数字 按位与 的结果（包含 left 、right 端点）。



示例 1：

输入：left = 5, right = 7
输出：4
示例 2：

输入：left = 0, right = 0
输出：0
示例 3：

输入：left = 1, right = 2147483647
输出：0


提示：

0 <= left <= right <= 231 - 1
 */
fun rangeBitwiseAnd(left: Int, right: Int): Int {
    if (right == left) return left
    val common = (left xor right).takeHighestOneBit().shl(1).minus(1).inv()
    return common and left
}

/*
9. 回文数
已解答
简单
相关标签
premium lock icon
相关企业
提示
给你一个整数 x ，如果 x 是一个回文整数，返回 true ；否则，返回 false 。

回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。

例如，121 是回文，而 123 不是。


示例 1：

输入：x = 121
输出：true
示例 2：

输入：x = -121
输出：false
解释：从左向右读, 为 -121 。 从右向左读, 为 121- 。因此它不是一个回文数。
示例 3：

输入：x = 10
输出：false
解释：从右向左读, 为 01 。因此它不是一个回文数。


提示：

-231 <= x <= 231 - 1


进阶：你能不将整数转为字符串来解决这个问题吗？
 */
fun isPalindrome(x: Int): Boolean {
    if (x < 0) return false
    val digits = buildList {
        var x = x
        while (x > 0) {
            add(x % 10)
            x /= 10
        }
    }
    return digits == digits.reversed()
}

/*
66. 加一
已解答
简单
相关标签
premium lock icon
相关企业
给定一个表示 大整数 的整数数组 digits，其中 digits[i] 是整数的第 i 位数字。这些数字按从左到右，从最高位到最低位排列。这个大整数不包含任何前导 0。

将大整数加 1，并返回结果的数字数组。



示例 1：

输入：digits = [1,2,3]
输出：[1,2,4]
解释：输入数组表示数字 123。
加 1 后得到 123 + 1 = 124。
因此，结果应该是 [1,2,4]。
示例 2：

输入：digits = [4,3,2,1]
输出：[4,3,2,2]
解释：输入数组表示数字 4321。
加 1 后得到 4321 + 1 = 4322。
因此，结果应该是 [4,3,2,2]。
示例 3：

输入：digits = [9]
输出：[1,0]
解释：输入数组表示数字 9。
加 1 得到了 9 + 1 = 10。
因此，结果应该是 [1,0]。


提示：

1 <= digits.length <= 100
0 <= digits[i] <= 9
digits 不包含任何前导 0。
 */
fun plusOne(digits: IntArray): IntArray {
    return sequence {
        var current = 1
        digits.reversedArray().forEach { n ->
            current += n
            yield(current % 10)
            current /= 10
        }
        if (current != 0) yield(current)
    }.toList().toIntArray().reversedArray()
}

/*

代码
测试用例
测试结果
测试结果
172. 阶乘后的零
已解答
中等
相关标签
premium lock icon
相关企业
给定一个整数 n ，返回 n! 结果中尾随零的数量。

提示 n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1



示例 1：

输入：n = 3
输出：0
解释：3! = 6 ，不含尾随 0
示例 2：

输入：n = 5
输出：1
解释：5! = 120 ，有一个尾随 0
示例 3：

输入：n = 0
输出：0


提示：

0 <= n <= 104


进阶：你可以设计并实现对数时间复杂度的算法来解决此问题吗？
 */
fun trailingZeroes(n: Int): Int {
    var fiveCount = 0
    var currentFiveBase = 5
    while (currentFiveBase <= n) {
        fiveCount += n / currentFiveBase
        currentFiveBase *= 5
    }
    return fiveCount
}

/*

代码
测试用例
测试结果
测试结果
69. x 的平方根
已解答
简单
相关标签
premium lock icon
相关企业
提示
给你一个非负整数 x ，计算并返回 x 的 算术平方根 。

由于返回类型是整数，结果只保留 整数部分 ，小数部分将被 舍去 。

注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。



示例 1：

输入：x = 4
输出：2
示例 2：

输入：x = 8
输出：2
解释：8 的算术平方根是 2.82842..., 由于返回类型是整数，小数部分将被舍去。


提示：

0 <= x <= 231 - 1
 */
fun mySqrt(x: Int): Int {
    if (x <= 1) return x
    fun lowerBound(begin: Long, end: Long, k: Long): Long {
        if (begin + 1 >= end) return begin
        val mid = begin + (end - begin) / 2
        return if (mid * mid <= k) lowerBound(mid, end, k)
        else lowerBound(begin, mid, k)
    }
    return lowerBound(0, x.toLong(), x.toLong()).toInt()
}

/*
50. Pow(x, n)
已解答
中等
相关标签
premium lock icon
相关企业
实现 pow(x, n) ，即计算 x 的整数 n 次幂函数（即，xn ）。



示例 1：

输入：x = 2.00000, n = 10
输出：1024.00000
示例 2：

输入：x = 2.10000, n = 3
输出：9.26100
示例 3：

输入：x = 2.00000, n = -2
输出：0.25000
解释：2-2 = 1/22 = 1/4 = 0.25


提示：

-100.0 < x < 100.0
-231 <= n <= 231-1
n 是一个整数
要么 x 不为零，要么 n > 0 。
-104 <= xn <= 104
 */
fun myPow(x: Double, n: Int): Double {
    fun impl(x: Double, n: Long): Double = when {
        n < 0 -> impl(1 / x, -n)
        n == 0L -> 1.0
        n % 2 == 1L -> x * impl(x * x, n / 2L)
        else -> impl(x * x, n / 2L)
    }
    return impl(x, n.toLong())
}

/*
149. 直线上最多的点数
已解答
困难
相关标签
premium lock icon
相关企业
给你一个数组 points ，其中 points[i] = [xi, yi] 表示 X-Y 平面上的一个点。求最多有多少个点在同一条直线上。



示例 1：


输入：points = [[1,1],[2,2],[3,3]]
输出：3
示例 2：


输入：points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
输出：4


提示：

1 <= points.length <= 300
points[i].length == 2
-104 <= xi, yi <= 104
points 中的所有点 互不相同
 */
fun maxPoints(points: Array<IntArray>): Int {
    fun isOnSameLine(a: Pair<Int, Int>, b: Pair<Int, Int>, c: Pair<Int, Int>): Boolean {
        val (x1, y1) = a
        val (x2, y2) = b
        val (x3, y3) = c
        return (x1 - x2) * (y1 - y3) == (x1 - x3) * (y1 - y2)
    }
    var maxMatch = 0
    for (index1 in 0..<points.size) {
        val (x1, y1) = points[index1]
        for (index2 in index1 + 1..<points.size) {
            val (x2, y2) = points[index2]
            var matchCount = 0
            for (index3 in index2 + 1..<points.size) {
                val (x3, y3) = points[index3]
                if (isOnSameLine(x1 to y1, x2 to y2, x3 to y3))
                    matchCount++
            }
            if (matchCount != 0)
                maxMatch = maxOf(maxMatch, matchCount + 2)
        }
    }
    if (maxMatch == 0) return points.size.coerceAtMost(2)
    return maxMatch
}