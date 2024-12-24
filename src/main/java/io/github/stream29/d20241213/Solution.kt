package io.github.stream29.d20241213

/*
289. 生命游戏
中等
根据 百度百科 ， 生命游戏 ，简称为 生命 ，是英国数学家约翰·何顿·康威在 1970 年发明的细胞自动机。

给定一个包含 m × n 个格子的面板，每一个格子都可以看成是一个细胞。每个细胞都具有一个初始状态： 1 即为 活细胞 （live），或 0 即为 死细胞 （dead）。每个细胞与其八个相邻位置（水平，垂直，对角线）的细胞都遵循以下四条生存定律：

如果活细胞周围八个位置的活细胞数少于两个，则该位置活细胞死亡；
如果活细胞周围八个位置有两个或三个活细胞，则该位置活细胞仍然存活；
如果活细胞周围八个位置有超过三个活细胞，则该位置活细胞死亡；
如果死细胞周围正好有三个活细胞，则该位置死细胞复活；
下一个状态是通过将上述规则同时应用于当前状态下的每个细胞所形成的，其中细胞的出生和死亡是 同时 发生的。给你 m x n 网格面板 board 的当前状态，返回下一个状态。

给定当前 board 的状态，更新 board 到下一个状态。

注意 你不需要返回任何东西。

示例 1：


输入：board = [[0,1,0],[0,0,1],[1,1,1],[0,0,0]]
输出：[[0,0,0],[1,0,1],[0,1,1],[0,1,0]]
示例 2：


输入：board = [[1,1],[1,0]]
输出：[[1,1],[1,1]]


提示：

m == board.length
n == board[i].length
1 <= m, n <= 25
board[i][j] 为 0 或 1
 */

fun gameOfLife(board: Array<IntArray>): Unit {
    operator fun Pair<Int, Int>.plus(other: Pair<Int, Int>) = first + other.first to second + other.second
    val round = listOf(1 to 0, 1 to 1, 0 to 1, -1 to 1, -1 to 0, -1 to -1, 0 to -1, 1 to -1)

    var backup1 = board[0].copyOf()
    var backup0 = board[0].copyOf()
    var nowY = 0

    fun access(x: Int, y: Int): Int {
        if (x < 0 || x >= backup0.size || y < 0 || y >= board.size) return 0
        if (y == nowY) return backup0[x]
        if (y == nowY - 1) return backup1[x]
        return board[y][x]
    }

    for (y in board.indices) {
        backup1 = backup0
        backup0 = board[y].copyOf()
        nowY = y

        for (x in board[y].indices) {
            val count = round.asSequence().map { it + (x to y) }.count { access(it.first, it.second) == 1 }
            if (board[y][x] == 1) {
                if (count < 2 || count > 3) board[y][x] = 0;
            } else {
                if (count == 3) board[y][x] = 1
            }
        }
    }
}

/*
383. 赎金信
简单
相关标签
相关企业
给你两个字符串：ransomNote 和 magazine ，判断 ransomNote 能不能由 magazine 里面的字符构成。

如果可以，返回 true ；否则返回 false 。

magazine 中的每个字符只能在 ransomNote 中使用一次。



示例 1：

输入：ransomNote = "a", magazine = "b"
输出：false
示例 2：

输入：ransomNote = "aa", magazine = "ab"
输出：false
示例 3：

输入：ransomNote = "aa", magazine = "aab"
输出：true


提示：

1 <= ransomNote.length, magazine.length <= 105
ransomNote 和 magazine 由小写英文字母组成
 */

fun canConstruct(ransomNote: String, magazine: String): Boolean {
    val materials = magazine.groupingBy { it }.eachCount()
    ransomNote.groupingBy { it }.eachCount().forEach{ (k, v) ->
        val occur = materials[k]
        if(occur == null || occur < v) return false
    }
    return true
}

/*
205. 同构字符串
简单
相关标签
相关企业
给定两个字符串 s 和 t ，判断它们是否是同构的。

如果 s 中的字符可以按某种映射关系替换得到 t ，那么这两个字符串是同构的。

每个出现的字符都应当映射到另一个字符，同时不改变字符的顺序。不同字符不能映射到同一个字符上，相同字符只能映射到同一个字符上，字符可以映射到自己本身。



示例 1:

输入：s = "egg", t = "add"
输出：true
示例 2：

输入：s = "foo", t = "bar"
输出：false
示例 3：

输入：s = "paper", t = "title"
输出：true


提示：


1 <= s.length <= 5 * 104
t.length == s.length
s 和 t 由任意有效的 ASCII 字符组成
 */

fun String.patternSequence(): Sequence<Int> {
    val occurMap = mutableMapOf<Char,Int>()
    return asSequence().map { char ->
        occurMap[char] ?: occurMap.size.also { occurMap[char] = it }
    }
}
fun isIsomorphic(s: String, t: String): Boolean {
    return s.patternSequence().toList() == t.patternSequence().toList()
}