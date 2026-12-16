[← Back to Trees & Tries](../../README.md)

# 🧩 #14 — Longest Common Prefix (Python)

## 📖 Problem Statement

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

**Example 1:**
    
    
    **Input:** strs = ["flower","flow","flight"]
    **Output:** "fl"
    

**Example 2:**
    
    
    **Input:** strs = ["dog","racecar","car"]
    **Output:** ""
    **Explanation:** There is no common prefix among the input strings.
    

**Constraints:**

  * `1 <= strs.length <= 200`
  * `0 <= strs[i].length <= 200`
  * `strs[i]` consists of only lowercase English letters if it is non-empty.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0014_LongestCommonPrefix_Approach1_test.py`](../../../../../../test/python/trees/lc_0014_longest_common_prefix/Solution0014_LongestCommonPrefix_Approach1_test.py) · [`Solution0014_LongestCommonPrefix_Approach2_test.py`](../../../../../../test/python/trees/lc_0014_longest_common_prefix/Solution0014_LongestCommonPrefix_Approach2_test.py) · [`Solution0014_LongestCommonPrefix_Approach3_test.py`](../../../../../../test/python/trees/lc_0014_longest_common_prefix/Solution0014_LongestCommonPrefix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0014_LongestCommonPrefix_Approach1.py`](./Solution0014_LongestCommonPrefix_Approach1.py)

```python
class Solution0014_LongestCommonPrefix_Approach1:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        if len(strs) == 0:
            return ""
        prefix = strs[0]
        for i in range(1, len(strs)):
            while strs[i].find(prefix) != 0:
                prefix = prefix[0 : len(prefix) - 1]
                if prefix == "":
                    return ""
        return prefix
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0014_LongestCommonPrefix_Approach2.py`](./Solution0014_LongestCommonPrefix_Approach2.py)

```python
class Solution0014_LongestCommonPrefix_Approach2:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        if strs == None or len(strs) == 0:
            return ""
        for i in range(len(strs[0])):
            c = strs[0][i]
            for j in range(1, len(strs)):
                if i == len(strs[j]) or strs[j][i] != c:
                    return strs[0][0:i]
        return strs[0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0014_LongestCommonPrefix_Approach3.py`](./Solution0014_LongestCommonPrefix_Approach3.py)

```python
class Solution0014_LongestCommonPrefix_Approach3:
    def longestCommonPrefix(self, strs):
        if not strs:
            return ""

        def LCP(left, right):
            min_len = min(len(left), len(right))
            for i in range(min_len):
                if left[i] != right[i]:
                    return left[:i]
            return left[:min_len]

        def divide_and_conquer(strs, l, r):
            if l == r:
                return strs[l]
            else:
                mid = (l + r) // 2
                lcpLeft = divide_and_conquer(strs, l, mid)
                lcpRight = divide_and_conquer(strs, mid + 1, r)
                return LCP(lcpLeft, lcpRight)

        return divide_and_conquer(strs, 0, len(strs) - 1)
```
