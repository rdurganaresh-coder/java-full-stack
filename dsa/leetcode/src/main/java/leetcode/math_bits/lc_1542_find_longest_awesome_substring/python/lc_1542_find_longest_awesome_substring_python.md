[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1542 — Find Longest Awesome Substring (Python)

## 📖 Problem Statement

You are given a string `s`. An **awesome** substring is a non-empty substring of `s` such that we can make any number of swaps in order to make it a palindrome.

Return _the length of the maximum length**awesome substring** of_ `s`.

**Example 1:**
    
    
    **Input:** s = "3242415"
    **Output:** 5
    **Explanation:** "24241" is the longest awesome substring, we can form the palindrome "24142" with some swaps.
    

**Example 2:**
    
    
    **Input:** s = "12345678"
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** s = "213123"
    **Output:** 6
    **Explanation:** "213123" is the longest awesome substring, we can form the palindrome "231132" with some swaps.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1542_FindLongestAwesomeSubstring_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1542_find_longest_awesome_substring/Solution1542_FindLongestAwesomeSubstring_Approach1_test.py) · [`Solution1542_FindLongestAwesomeSubstring_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1542_find_longest_awesome_substring/Solution1542_FindLongestAwesomeSubstring_Approach2_test.py) · [`Solution1542_FindLongestAwesomeSubstring_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1542_find_longest_awesome_substring/Solution1542_FindLongestAwesomeSubstring_Approach3_test.py)

### 🐍 Python 1: Find Longest Awesome Substring — Bitmasking & Prefix Parity Optimization. — [`Solution1542_FindLongestAwesomeSubstring_Approach1.py`](./Solution1542_FindLongestAwesomeSubstring_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-longest-awesome-substring/solutions/8096240/)_

```python
class Solution1542_FindLongestAwesomeSubstring_Approach1:
    def longestAwesome(self, s: str) -> int:
        n = len(s)
        mask = {}
        cur_mask = 0b0000000000
        perfect_is_naaaaaa = 0b0000000000
        mask[cur_mask] = -1
        ans = 1
        for i in range(n):
            num = int(s[i])
            cur_mask ^= 1 << num
            need_mask = perfect_is_naaaaaa ^ cur_mask
            # all
            if need_mask in mask:
                ans = max(ans, i - mask[need_mask])
            # drop 1
            for bit in range(10):
                n_need_max = need_mask ^ (1 << bit)
                if n_need_max in mask:
                    ans = max(ans, i - mask[n_need_max])

            if cur_mask not in mask:
                mask[cur_mask] = i

        return ans
```

### 🐍 Python 2: Easy to understand | LC 1371 and LC 1542 and LC 1915 | These questions help you to build intution — [`Solution1542_FindLongestAwesomeSubstring_Approach2.py`](./Solution1542_FindLongestAwesomeSubstring_Approach2.py)

```python
class Solution1542_FindLongestAwesomeSubstring_Approach2:
    def longestAwesome(self, s: str) -> int:
        mp = {0:-1}
        xr=0
        ans = 0
        for j,ch in enumerate(s):
            bit = 1<<(ord(ch)-ord('0'))
            xr^=bit
            if xr in mp:
                ans = max(ans,j-mp.get(xr,0))

            for i in range(10):
                bit = 1<<i
                check = xr^bit
                if check in mp:
                    ans = max(ans,j-mp.get(check,0))

            if xr not in mp:
                mp[xr] = j
        return ans
```

### 🐍 Python 3: Prefix Parity Bitmask (Palindrome-Rearrangement Check)   — [`Solution1542_FindLongestAwesomeSubstring_Approach3.py`](./Solution1542_FindLongestAwesomeSubstring_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-longest-awesome-substring/solutions/8287021/)_

```python
class Solution1542_FindLongestAwesomeSubstring_Approach3:
    def longestAwesome(self, s: str) -> int:
        first = {0: -1}   # mask -> earliest index
        mask = 0
        ans = 0

        for i, ch in enumerate(s):
            d = ord(ch) - ord('0')
            mask ^= (1 << d)

            # Case 1: all even counts
            if mask in first:
                ans = max(ans, i - first[mask])
            else:
                first[mask] = i

            # Case 2: exactly one odd count
            for b in range(10):
                m2 = mask ^ (1 << b)
                if m2 in first:
                    ans = max(ans, i - first[m2])

        return ans
```
