[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1297 — Maximum Number of Occurrences of a Substring (Python)

## 📖 Problem Statement

Given a string `s`, return the maximum number of occurrences of **any** substring under the following rules:

  * The number of unique characters in the substring must be less than or equal to `maxLetters`.
  * The substring size must be between `minSize` and `maxSize` inclusive.



**Example 1:**
    
    
    **Input:** s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
    **Output:** 2
    **Explanation:** Substring "aab" has 2 occurrences in the original string.
    It satisfies the conditions, 2 unique letters and size 3 (between minSize and maxSize).
    

**Example 2:**
    
    
    **Input:** s = "aaaa", maxLetters = 1, minSize = 3, maxSize = 3
    **Output:** 2
    **Explanation:** Substring "aaa" occur 2 times in the string. It can overlap.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `1 <= maxLetters <= 26`
  * `1 <= minSize <= maxSize <= min(26, s.length)`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1297_maximum_number_of_occurrences_of_a_substring/Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1_test.py) · [`Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1297_maximum_number_of_occurrences_of_a_substring/Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach2_test.py)

### 🐍 Python 1: Python3 | Pure sliding window🔥 — [`Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1.py`](./Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used pure sliding window to solve this problem. I found it fairly complex, and took me a bit to wrap my head around it. But essentially, `maxSize` is useless, and we don't use it at all. All substrings should be size of `minSize` for it to have the most frequencies. I also learned something really cool.
`dict[element] = dict.get(element, 0) + 1` will cover for both cases when that element exist in the dictionary or not.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/solutions/7221702/)_

```python
class Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1:
    def maxFreq(self, s: str, maxLetters: int, minSize: int, maxSize: int) -> int:
        count = {}
        left = 0
        res = 0
        unique = {}
        for right in range(len(s)):
            unique[s[right]] = unique.get(s[right], 0) + 1

            while len(unique) > maxLetters or right-left+1 > minSize:
                unique[s[left]] -= 1
                if unique[s[left]] == 0:
                    del unique[s[left]]
                left += 1

            curr = s[left:right + 1]
            if right - left + 1 == minSize and len(unique) <= maxLetters:
                count[curr] = count.get(curr, 0) + 1

                res = max(res, count[curr])

        return res
```

### 🐍 Python 2: ✅ Two Simple Lines of Code — [`Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach2.py`](./Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach2.py)

```python
class Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach2:
    def maxFreq(self, s: str, q: int, l: int, L: int) -> int:
        return max(Counter(t for t in findall(f'(?=(.{{{l}}}))',s)
            if len({*t})<=q).values(),default=0)
```
