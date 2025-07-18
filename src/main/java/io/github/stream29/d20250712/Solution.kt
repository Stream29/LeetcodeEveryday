package io.github.stream29.d20250712

/*
207. 课程表
已解答
中等
相关标签
premium lock icon
相关企业
提示
你这个学期必须选修 numCourses 门课程，记为 0 到 numCourses - 1 。

在选修某些课程之前需要一些先修课程。 先修课程按数组 prerequisites 给出，其中 prerequisites[i] = [ai, bi] ，表示如果要学习课程 ai 则 必须 先学习课程  bi 。

例如，先修课程对 [0, 1] 表示：想要学习课程 0 ，你需要先完成课程 1 。
请你判断是否可能完成所有课程的学习？如果可以，返回 true ；否则，返回 false 。



示例 1：

输入：numCourses = 2, prerequisites = [[1,0]]
输出：true
解释：总共有 2 门课程。学习课程 1 之前，你需要完成课程 0 。这是可能的。
示例 2：

输入：numCourses = 2, prerequisites = [[1,0],[0,1]]
输出：false
解释：总共有 2 门课程。学习课程 1 之前，你需要先完成​课程 0 ；并且学习课程 0 之前，你还应先完成课程 1 。这是不可能的。


提示：

1 <= numCourses <= 2000
0 <= prerequisites.length <= 5000
prerequisites[i].length == 2
0 <= ai, bi < numCourses
prerequisites[i] 中的所有课程对 互不相同
 */
fun canFinish(numCourses: Int, prerequisites: Array<IntArray>): Boolean {
    // build graph
    val graph = buildList { repeat(numCourses) { add(mutableListOf<Int>()) } }
    for ((to, from) in prerequisites) {
        graph[from].add(to)
    }
    val visited = mutableSetOf<Int>()
    fun findRoot(): Int? {
        for (i in graph.indices) {
            if (graph[i].isEmpty() && i !in visited) {
                visited += i
                return i
            }
        }
        return null
    }
    while (true) {
        val root = findRoot() ?: return visited.size == numCourses
        for (edges in graph) {
            edges.remove(root)
        }
    }
}

/*
210. 课程表 II
已解答
中等
相关标签
premium lock icon
相关企业
提示
现在你总共有 numCourses 门课需要选，记为 0 到 numCourses - 1。给你一个数组 prerequisites ，其中 prerequisites[i] = [ai, bi] ，表示在选修课程 ai 前 必须 先选修 bi 。

例如，想要学习课程 0 ，你需要先完成课程 1 ，我们用一个匹配来表示：[0,1] 。
返回你为了学完所有课程所安排的学习顺序。可能会有多个正确的顺序，你只要返回 任意一种 就可以了。如果不可能完成所有课程，返回 一个空数组 。



示例 1：

输入：numCourses = 2, prerequisites = [[1,0]]
输出：[0,1]
解释：总共有 2 门课程。要学习课程 1，你需要先完成课程 0。因此，正确的课程顺序为 [0,1] 。
示例 2：

输入：numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
输出：[0,2,1,3]
解释：总共有 4 门课程。要学习课程 3，你应该先完成课程 1 和课程 2。并且课程 1 和课程 2 都应该排在课程 0 之后。
因此，一个正确的课程顺序是 [0,1,2,3] 。另一个正确的排序是 [0,2,1,3] 。
示例 3：

输入：numCourses = 1, prerequisites = []
输出：[0]


提示：
1 <= numCourses <= 2000
0 <= prerequisites.length <= numCourses * (numCourses - 1)
prerequisites[i].length == 2
0 <= ai, bi < numCourses
ai != bi
所有[ai, bi] 互不相同
 */
fun findOrder(numCourses: Int, prerequisites: Array<IntArray>): IntArray {
    // build graph
    val graph = buildList { repeat(numCourses) { add(mutableListOf<Int>()) } }
    for ((to, from) in prerequisites) {
        graph[to].add(from)
    }
    val visited = mutableSetOf<Int>()
    fun findRoot(): Int? {
        for (i in graph.indices) {
            if (graph[i].isEmpty() && i !in visited) {
                visited += i
                return i
            }
        }
        return null
    }
    while (true) {
        val root = findRoot() ?: return if (visited.size == numCourses) visited.toIntArray() else intArrayOf()
        for (edges in graph) {
            edges.remove(root)
        }
    }
}

/*
909. 蛇梯棋
已解答
中等
相关标签
premium lock icon
相关企业
给你一个大小为 n x n 的整数矩阵 board ，方格按从 1 到 n2 编号，编号遵循 转行交替方式 ，从左下角开始 （即，从 board[n - 1][0] 开始）的每一行改变方向。

你一开始位于棋盘上的方格  1。每一回合，玩家需要从当前方格 curr 开始出发，按下述要求前进：

选定目标方格 next ，目标方格的编号在范围 [curr + 1, min(curr + 6, n2)] 。
该选择模拟了掷 六面体骰子 的情景，无论棋盘大小如何，玩家最多只能有 6 个目的地。
传送玩家：如果目标方格 next 处存在蛇或梯子，那么玩家会传送到蛇或梯子的目的地。否则，玩家传送到目标方格 next 。
当玩家到达编号 n2 的方格时，游戏结束。
如果 board[r][c] != -1 ，位于 r 行 c 列的棋盘格中可能存在 “蛇” 或 “梯子”。那个蛇或梯子的目的地将会是 board[r][c]。编号为 1 和 n2 的方格不是任何蛇或梯子的起点。

注意，玩家在每次掷骰的前进过程中最多只能爬过蛇或梯子一次：就算目的地是另一条蛇或梯子的起点，玩家也 不能 继续移动。

举个例子，假设棋盘是 [[-1,4],[-1,3]] ，第一次移动，玩家的目标方格是 2 。那么这个玩家将会顺着梯子到达方格 3 ，但 不能 顺着方格 3 上的梯子前往方格 4 。（简单来说，类似飞行棋，玩家掷出骰子点数后移动对应格数，遇到单向的路径（即梯子或蛇）可以直接跳到路径的终点，但如果多个路径首尾相连，也不能连续跳多个路径）
返回达到编号为 n2 的方格所需的最少掷骰次数，如果不可能，则返回 -1。



示例 1：


输入：board = [[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,35,-1,-1,13,-1],[-1,-1,-1,-1,-1,-1],[-1,15,-1,-1,-1,-1]]
输出：4
解释：
首先，从方格 1 [第 5 行，第 0 列] 开始。
先决定移动到方格 2 ，并必须爬过梯子移动到到方格 15 。
然后决定移动到方格 17 [第 3 行，第 4 列]，必须爬过蛇到方格 13 。
接着决定移动到方格 14 ，且必须通过梯子移动到方格 35 。
最后决定移动到方格 36 , 游戏结束。
可以证明需要至少 4 次移动才能到达最后一个方格，所以答案是 4 。
示例 2：

输入：board = [[-1,-1],[-1,3]]
输出：1


提示：

n == board.length == board[i].length
2 <= n <= 20
board[i][j] 的值是 -1 或在范围 [1, n2] 内
编号为 1 和 n2 的方格上没有蛇或梯子
 */
fun snakesAndLadders(board: Array<IntArray>): Int {
    val axis = buildList {
        add(-1)
        for ((index, line) in board.reversed().withIndex()) {
            if (index % 2 == 0) addAll(line.toList())
            else addAll(line.reversed())
        }
    }
    val start = 1
    val target = axis.size - 1

    data class State(
        val index: Int,
        val step: Int,
    )

    fun next(index: Int): List<Int> =
        (index + 1..minOf(index + 6, target)).map { next ->
            if (axis[next] == -1) next
            else axis[next]
        }


    val visited = mutableSetOf<Int>()
    val queue = ArrayDeque<State>()
    queue.add(State(start, 0))
    while (queue.isNotEmpty()) {
        val (index, step) = queue.removeFirst()
        if (index == target) return step
        if (index in visited) continue
        visited += index
        next(index).forEach { queue.add(State(it, step + 1)) }
    }
    return -1
}

/*
433. 最小基因变化
已解答
中等
相关标签
premium lock icon
相关企业
基因序列可以表示为一条由 8 个字符组成的字符串，其中每个字符都是 'A'、'C'、'G' 和 'T' 之一。

假设我们需要调查从基因序列 start 变为 end 所发生的基因变化。一次基因变化就意味着这个基因序列中的一个字符发生了变化。

例如，"AACCGGTT" --> "AACCGGTA" 就是一次基因变化。
另有一个基因库 bank 记录了所有有效的基因变化，只有基因库中的基因才是有效的基因序列。（变化后的基因必须位于基因库 bank 中）

给你两个基因序列 start 和 end ，以及一个基因库 bank ，请你找出并返回能够使 start 变化为 end 所需的最少变化次数。如果无法完成此基因变化，返回 -1 。

注意：起始基因序列 start 默认是有效的，但是它并不一定会出现在基因库中。



示例 1：

输入：start = "AACCGGTT", end = "AACCGGTA", bank = ["AACCGGTA"]
输出：1
示例 2：

输入：start = "AACCGGTT", end = "AAACGGTA", bank = ["AACCGGTA","AACCGCTA","AAACGGTA"]
输出：2
示例 3：

输入：start = "AAAAACCC", end = "AACCCCCC", bank = ["AAAACCCC","AAACCCCC","AACCCCCC"]
输出：3


提示：

start.length == 8
end.length == 8
0 <= bank.length <= 10
bank[i].length == 8
start、end 和 bank[i] 仅由字符 ['A', 'C', 'G', 'T'] 组成
 */
fun minMutation(startGene: String, endGene: String, bank: Array<String>): Int {
    if (bank.none { it == endGene }) return -1
    fun diff(s1: String, s2: String): Int = s1.zip(s2).count { it.first != it.second }
    val valid = bank.toSet() + startGene + endGene
    val visited = mutableSetOf<String>()

    data class State(
        val gene: String,
        val step: Int,
    )

    val queue = ArrayDeque<State>()
    queue.add(State(startGene, 0))
    while (queue.isNotEmpty()) {
        val (gene, step) = queue.removeFirst()
        if (gene == endGene) return step
        if (gene in visited) continue
        if (gene !in valid) continue
        visited += gene
        valid.filter { diff(gene, it) == 1 }.forEach { queue.add(State(it, step + 1)) }
    }
    return -1
}

/*
127. 单词接龙
已解答
困难
相关标签
premium lock icon
相关企业
字典 wordList 中从单词 beginWord 到 endWord 的 转换序列 是一个按下述规格形成的序列 beginWord -> s1 -> s2 -> ... -> sk：

每一对相邻的单词只差一个字母。
 对于 1 <= i <= k 时，每个 si 都在 wordList 中。注意， beginWord 不需要在 wordList 中。
sk == endWord
给你两个单词 beginWord 和 endWord 和一个字典 wordList ，返回 从 beginWord 到 endWord 的 最短转换序列 中的 单词数目 。如果不存在这样的转换序列，返回 0 。


示例 1：

输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
输出：5
解释：一个最短转换序列是 "hit" -> "hot" -> "dot" -> "dog" -> "cog", 返回它的长度 5。
示例 2：

输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
输出：0
解释：endWord "cog" 不在字典中，所以无法进行转换。


提示：

1 <= beginWord.length <= 10
endWord.length == beginWord.length
1 <= wordList.length <= 5000
wordList[i].length == beginWord.length
beginWord、endWord 和 wordList[i] 由小写英文字母组成
beginWord != endWord
wordList 中的所有字符串 互不相同
 */
fun ladderLength(startGene: String, endGene: String, bank: List<String>): Int {
    if (bank.none { it == endGene }) return 0
    fun diff(s1: String, s2: String): Int = s1.zip(s2).count { it.first != it.second }
    val valid = bank.toSet() + startGene + endGene
    val visited = mutableSetOf<String>()

    data class State(
        val gene: String,
        val step: Int,
    )

    val queue = ArrayDeque<State>()
    queue.add(State(startGene, 1))
    while (queue.isNotEmpty()) {
        val (gene, step) = queue.removeFirst()
        if (gene == endGene) return step
        if (gene in visited) continue
        if (gene !in valid) continue
        visited += gene
        valid.filter { diff(gene, it) == 1 }.forEach { queue.add(State(it, step + 1)) }
    }
    return 0
}

/*
208. 实现 Trie (前缀树)
已解答
中等
相关标签
premium lock icon
相关企业
Trie（发音类似 "try"）或者说 前缀树 是一种树形数据结构，用于高效地存储和检索字符串数据集中的键。这一数据结构有相当多的应用情景，例如自动补全和拼写检查。

请你实现 Trie 类：

Trie() 初始化前缀树对象。
void insert(String word) 向前缀树中插入字符串 word 。
boolean search(String word) 如果字符串 word 在前缀树中，返回 true（即，在检索之前已经插入）；否则，返回 false 。
boolean startsWith(String prefix) 如果之前已经插入的字符串 word 的前缀之一为 prefix ，返回 true ；否则，返回 false 。


示例：

输入
["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
[[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
输出
[null, null, true, false, true, null, true]

解释
Trie trie = new Trie();
trie.insert("apple");
trie.search("apple");   // 返回 True
trie.search("app");     // 返回 False
trie.startsWith("app"); // 返回 True
trie.insert("app");
trie.search("app");     // 返回 True


提示：

1 <= word.length, prefix.length <= 2000
word 和 prefix 仅由小写英文字母组成
insert、search 和 startsWith 调用次数 总计 不超过 3 * 104 次
 */
class Trie() {
    data class Node(
        val children: MutableMap<Char, Node> = mutableMapOf(),
        var leaf: Boolean = false,
    )

    fun Node.insert(word: String) {
        if (word.isEmpty()) {
            leaf = true
            return
        }
        val nextChar = word[0]
        val nextNode = children.getOrPut(nextChar) { Node() }
        nextNode.insert(word.substring(1))
    }

    fun Node.search(word: String): Boolean {
        if (word.isEmpty()) return leaf
        val nextChar = word[0]
        val nextNode = children[nextChar] ?: return false
        return nextNode.search(word.substring(1))
    }

    fun Node.startsWith(prefix: String): Boolean {
        if (prefix.isEmpty()) return true
        val nextChar = prefix[0]
        val nextNode = children[nextChar] ?: return false
        return nextNode.startsWith(prefix.substring(1))
    }

    val root = Node()

    fun insert(word: String) {
        root.insert(word)
    }

    fun search(word: String): Boolean {
        return root.search(word)
    }

    fun startsWith(prefix: String): Boolean {
        return root.startsWith(prefix)
    }
}

/*
211. 添加与搜索单词 - 数据结构设计
已解答
中等
相关标签
premium lock icon
相关企业
提示
请你设计一个数据结构，支持 添加新单词 和 查找字符串是否与任何先前添加的字符串匹配 。

实现词典类 WordDictionary ：

WordDictionary() 初始化词典对象
void addWord(word) 将 word 添加到数据结构中，之后可以对它进行匹配
bool search(word) 如果数据结构中存在字符串与 word 匹配，则返回 true ；否则，返回  false 。word 中可能包含一些 '.' ，每个 . 都可以表示任何一个字母。


示例：

输入：
["WordDictionary","addWord","addWord","addWord","search","search","search","search"]
[[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]
输出：
[null,null,null,null,false,true,true,true]

解释：
WordDictionary wordDictionary = new WordDictionary();
wordDictionary.addWord("bad");
wordDictionary.addWord("dad");
wordDictionary.addWord("mad");
wordDictionary.search("pad"); // 返回 False
wordDictionary.search("bad"); // 返回 True
wordDictionary.search(".ad"); // 返回 True
wordDictionary.search("b.."); // 返回 True


提示：

1 <= word.length <= 25
addWord 中的 word 由小写英文字母组成
search 中的 word 由 '.' 或小写英文字母组成
最多调用 104 次 addWord 和 search
 */
class WordDictionary(
    val value: Char = ' '
) {
    val entries: MutableList<WordDictionary> = mutableListOf()
    var leaf: Boolean = false
    fun addWord(word: String) {
        if (word.isEmpty()) {
            leaf = true
            return
        }
        val nextNode = entries.firstOrNull { it.value == word[0] }
            ?: WordDictionary(word[0]).also { entries.add(it) }
        nextNode.addWord(word.substring(1))
    }

    fun search(word: String): Boolean {
        if (word.isEmpty()) return leaf
        if (word[0] == '.')
            return entries.any { it.search(word.substring(1)) }
        return entries.firstOrNull { it.value == word[0] }?.search(word.substring(1)) ?: false
    }
}

/*
212. 单词搜索 II
已解答
困难
相关标签
premium lock icon
相关企业
提示
给定一个 m x n 二维字符网格 board 和一个单词（字符串）列表 words， 返回所有二维网格上的单词 。

单词必须按照字母顺序，通过 相邻的单元格 内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母在一个单词中不允许被重复使用。



示例 1：


输入：board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
输出：["eat","oath"]
示例 2：


输入：board = [["a","b"],["c","d"]], words = ["abcb"]
输出：[]


提示：

m == board.length
n == board[i].length
1 <= m, n <= 12
board[i][j] 是一个小写英文字母
1 <= words.length <= 3 * 104
1 <= words[i].length <= 10
words[i] 由小写英文字母组成
words 中的所有字符串互不相同
 */
fun findWords(board: Array<CharArray>, words: Array<String>): List<String> {
    data class TrieNode(
        val children: MutableMap<Char, TrieNode> = mutableMapOf(),
        var leaf: Boolean = false,
    )
    fun TrieNode.insert(word: String) {
        if (word.isEmpty()) {
            leaf = true
            return
        }
        val nextNode = children.getOrPut(word[0]) { TrieNode() }
        nextNode.insert(word.substring(1))
    }
    val root = TrieNode()
    words.forEach { root.insert(it)}
    val xEnd = board.size
    val yEnd = board[0].size
    val result = mutableListOf<String>()
    fun dfs(x: Int, y: Int, root: TrieNode, history: Sequence<Char>) {
        if (x < 0 || x >= xEnd || y < 0 || y >= yEnd) return
        val char = board[x][y]
        val nextNode = root.children[char] ?: return
        if (!nextNode.leaf && nextNode.children.isEmpty()) {
            root.children.remove(char)
            return
        }
        board[x][y] = '@'
        val nextHistory = history + char
        if (nextNode.leaf) {
            nextNode.leaf = false
            result += nextHistory.joinToString("")
        }
        dfs(x + 1, y, nextNode, nextHistory)
        dfs(x - 1, y, nextNode, nextHistory)
        dfs(x, y + 1, nextNode, nextHistory)
        dfs(x, y - 1, nextNode, nextHistory)
        board[x][y] = char
    }
    for (x in 0 until xEnd) {
        for (y in 0 until yEnd) {
            dfs(x, y, root, emptySequence())
        }
    }
    return result
}