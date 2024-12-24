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