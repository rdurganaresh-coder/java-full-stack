[← Back to Dynamic Programming](../../README.md)

# 🧩 #1668 — Maximum Repeating Substring (Python)

## 📖 Problem Statement

For a string `sequence`, a string `word` is **`k`-repeating** if `word` concatenated `k` times is a substring of `sequence`. The `word`'s **maximum`k`-repeating value** is the highest value `k` where `word` is `k`-repeating in `sequence`. If `word` is not a substring of `sequence`, `word`'s maximum `k`-repeating value is `0`.

Given strings `sequence` and `word`, return _the**maximum`k`-repeating value** of `word` in `sequence`_.

**Example 1:**
    
    
    **Input:** sequence = "ababc", word = "ab"
    **Output:** 2
    **Explanation:** "abab" is a substring in "_abab_ c".
    

**Example 2:**
    
    
    **Input:** sequence = "ababc", word = "ba"
    **Output:** 1
    **Explanation:** "ba" is a substring in "a _ba_ bc". "baba" is not a substring in "ababc".
    

**Example 3:**
    
    
    **Input:** sequence = "ababc", word = "ac"
    **Output:** 0
    **Explanation:** "ac" is not a substring in "ababc". 
    

**Constraints:**

  * `1 <= sequence.length <= 100`
  * `1 <= word.length <= 100`
  * `sequence` and `word` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1668_MaximumRepeatingSubstring_Approach1_test.py`](../../../../../../test/python/dp/lc_1668_maximum_repeating_substring/Solution1668_MaximumRepeatingSubstring_Approach1_test.py) · [`Solution1668_MaximumRepeatingSubstring_Approach2_test.py`](../../../../../../test/python/dp/lc_1668_maximum_repeating_substring/Solution1668_MaximumRepeatingSubstring_Approach2_test.py)

### 🐍 Python 1: 🌟 Beats 100% and Simplest Solution Python3 💯🔥 — [`Solution1668_MaximumRepeatingSubstring_Approach1.py`](./Solution1668_MaximumRepeatingSubstring_Approach1.py)

```python
class Solution1668_MaximumRepeatingSubstring_Approach1:
    def maxRepeating(self, sequence: str, word: str) -> int:
        temp, res = word, 0
        while temp in sequence:
            res += 1
            temp += word
        return res
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution1668_MaximumRepeatingSubstring_Approach2.py`](./Solution1668_MaximumRepeatingSubstring_Approach2.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1 - Bisection**

Time complexity: $$O((n+m)*log(n))$$. Space complexity: $$O(n*m)$$. $$n$$ - s len, $$m$$ - w len.

**Code #1.2 - Shorter Version**

Time complexity: $$O((n+m)*log(A))$$. Space complexity: $$O(A*m)$$.

**Code #2 - Regexp**

**Code #3 - Smart Regexp**

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/maximum-repeating-substring/solutions/5775515/)_

```python
class Solution1668_MaximumRepeatingSubstring_Approach2:
    def maxRepeating(self, s: str, w: str) -> int:
        return bisect_left(range(len(s)+1),1,key=lambda k:w*k not in s)-1
```
