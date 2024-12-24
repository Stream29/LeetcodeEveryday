package io.github.stream29.d20241224

/*
290. 单词规律
简单
相关标签
相关企业
给定一种规律 pattern 和一个字符串 s ，判断 s 是否遵循相同的规律。

这里的 遵循 指完全匹配，例如， pattern 里的每个字母和字符串 s 中的每个非空单词之间存在着双向连接的对应规律。



示例1:

输入: pattern = "abba", s = "dog cat cat dog"
输出: true
示例 2:

输入:pattern = "abba", s = "dog cat cat fish"
输出: false
示例 3:

输入: pattern = "aaaa", s = "dog cat cat dog"
输出: false


提示:

1 <= pattern.length <= 300
pattern 只包含小写英文字母
1 <= s.length <= 3000
s 只包含小写英文字母和 ' '
s 不包含 任何前导或尾随对空格
s 中每个单词都被 单个空格 分隔
 */
fun wordPattern(pattern: String, s: String): Boolean {
    val wordList = s.split(' ')
    val wordMap = mutableMapOf<Char, String>()
    if (pattern.length != wordList.size) return false
    for (i in pattern.indices) {
        wordMap.putIfAbsent(pattern[i], wordList[i])
        if (wordMap[pattern[i]] != wordList[i]) return false
    }
    wordMap.values.toMutableList().let {
        if (it.size != it.distinct().size) return false
    }
    return true
}

/*
242. 有效的字母异位词
简单
相关标签
相关企业
给定两个字符串 s 和 t ，编写一个函数来判断 t 是否是 s 的
字母异位词
。



示例 1:

输入: s = "anagram", t = "nagaram"
输出: true
示例 2:

输入: s = "rat", t = "car"
输出: false


提示:

1 <= s.length, t.length <= 5 * 104
s 和 t 仅包含小写字母


进阶: 如果输入字符串包含 unicode 字符怎么办？你能否调整你的解法来应对这种情况？
 */
fun isAnagram(s: String, t: String): Boolean {
    fun String.toMap(): Map<Char, Int> {
        val map = mutableMapOf<Char, Int>()
        for (c in this) {
            map.compute(c) { _, v -> (v ?: 0) + 1 }
        }
        return map
    }
    return s.toMap() == t.toMap()
}

/*
49. 字母异位词分组
中等
相关标签
相关企业
给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。

字母异位词 是由重新排列源单词的所有字母得到的一个新单词。



示例 1:

输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
示例 2:

输入: strs = [""]
输出: [[""]]
示例 3:

输入: strs = ["a"]
输出: [["a"]]


提示：

1 <= strs.length <= 104
0 <= strs[i].length <= 100
strs[i] 仅包含小写字母
 */

fun groupAnagrams(strs: Array<String>): List<List<String>> {
    fun count(s: String): List<Int> {
        val count = MutableList(26) { 0 }
        for (c in s) {
            count[c - 'a']++
        }
        return count
    }
    return strs.groupBy { count(it) }.values.toList()
}