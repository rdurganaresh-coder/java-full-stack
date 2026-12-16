[← Back to Strings](../../README.md)

# 🧩 #2255 — Count Prefixes of a Given String (Python)

## 📖 Problem Statement

You are given a string array `words` and a string `s`, where `words[i]` and `s` comprise only of **lowercase English letters**.

Return _the**number of strings** in_ `words` _that are a**prefix** of_ `s`.

A **prefix** of a string is a substring that occurs at the beginning of the string. A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** words = ["a","b","c","ab","bc","abc"], s = "abc"
    **Output:** 3
    **Explanation:**
    The strings in words which are a prefix of s = "abc" are:
    "a", "ab", and "abc".
    Thus the number of strings in words which are a prefix of s is 3.

**Example 2:**
    
    
    **Input:** words = ["a","a"], s = "aa"
    **Output:** 2
    **Explanation:** Both of the strings are a prefix of s. 
    Note that the same string can occur multiple times in words, and it should be counted each time.

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length, s.length <= 10`
  * `words[i]` and `s` consist of lowercase English letters **only**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2255_CountPrefixesOfAGivenString_test.py`](../../../../../../test/python/strings/lc_2255_count_prefixes_of_a_given_string/Solution2255_CountPrefixesOfAGivenString_test.py)

### 🐍 Python 1: 100ms !!!| 5 Line Elegant Solution — [`Solution2255_CountPrefixesOfAGivenString.py`](./Solution2255_CountPrefixesOfAGivenString.py)

#### 📝 Explanation

**🛠️Approach**

Initialize count = 0.
Loop through each word in words.
For each word i, compare it with the first len(i) characters of s using slicing: s[0:len(i)].
If they match → it means i is a prefix.
Increase count.
After the loop, return count.

**⏱️ Complexity**

- Time complexity:
For each word, we check a substring of s.
If n = len(words) and m = max length of word,
The slicing and comparison take O(m) each.
Total = O(n·m).
- Space complexity:
We only store count (an integer).
No extra data structures used.
O(1).

_Explanation source: [original post](https://leetcode.com/problems/count-prefixes-of-a-given-string/solutions/7148069/)_

```python
class Solution2255_CountPrefixesOfAGivenString:
    def countPrefixes(self, words: List[str], s: str) -> int:

        count = 0

        for i in words:
            if s[0:len(i)] == i:
                count += 1
        return count
```
