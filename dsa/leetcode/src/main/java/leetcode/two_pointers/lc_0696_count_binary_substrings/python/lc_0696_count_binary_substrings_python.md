[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #696 — Count Binary Substrings (Python)

## 📖 Problem Statement

Given a binary string `s`, return the number of non-empty substrings that have the same number of `0`'s and `1`'s, and all the `0`'s and all the `1`'s in these substrings are grouped consecutively.

Substrings that occur multiple times are counted the number of times they occur.

**Example 1:**
    
    
    **Input:** s = "00110011"
    **Output:** 6
    **Explanation:** There are 6 substrings that have equal number of consecutive 1's and 0's: "0011", "01", "1100", "10", "0011", and "01".
    Notice that some of these substrings repeat and are counted the number of times they occur.
    Also, "00110011" is not a valid substring because all the 0's (and 1's) are not grouped together.
    

**Example 2:**
    
    
    **Input:** s = "10101"
    **Output:** 4
    **Explanation:** There are 4 substrings: "10", "01", "10", "01" that have equal number of consecutive 1's and 0's.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0696_CountBinarySubstrings_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0696_count_binary_substrings/Solution0696_CountBinarySubstrings_Approach1_test.py) · [`Solution0696_CountBinarySubstrings_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0696_count_binary_substrings/Solution0696_CountBinarySubstrings_Approach2_test.py) · [`Solution0696_CountBinarySubstrings_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0696_count_binary_substrings/Solution0696_CountBinarySubstrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0696_CountBinarySubstrings_Approach1.py`](./Solution0696_CountBinarySubstrings_Approach1.py)

```python
class Solution0696_CountBinarySubstrings_Approach1(object):
    def countBinarySubstrings(self, s):
        groups = [1]
        for i in xrange(1, len(s)):
            if s[i-1] != s[i]:
                groups.append(1)
            else:
                groups[-1] += 1

        ans = 0
        for i in xrange(1, len(groups)):
            ans += min(groups[i-1], groups[i])
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0696_CountBinarySubstrings_Approach2.py`](./Solution0696_CountBinarySubstrings_Approach2.py)

```python
class Solution0696_CountBinarySubstrings_Approach2(object):
    def countBinarySubstrings(self, s):
        groups = [len(list(v)) for _, v in itertools.groupby(s)]
        return sum(min(a, b) for a, b in zip(groups, groups[1:]))
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0696_CountBinarySubstrings_Approach3.py`](./Solution0696_CountBinarySubstrings_Approach3.py)

```python
class Solution0696_CountBinarySubstrings_Approach3(object):
    def countBinarySubstrings(self, s):
        ans, prev, cur = 0, 0, 1
        for i in xrange(1, len(s)):
            if s[i-1] != s[i]:
                ans += min(prev, cur)
                prev, cur = cur, 1
            else:
                cur += 1

        return ans + min(prev, cur)
```
