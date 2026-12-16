[← Back to Dynamic Programming](../../README.md)

# 🧩 #2311 — Longest Binary Subsequence Less Than or Equal to K (Python)

## 📖 Problem Statement

You are given a binary string `s` and a positive integer `k`.

Return _the length of the**longest** subsequence of _`s` _that makes up a**binary** number less than or equal to_ `k`.

Note:

  * The subsequence can contain **leading zeroes**.
  * The empty string is considered to be equal to `0`.
  * A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.



**Example 1:**
    
    
    **Input:** s = "1001010", k = 5
    **Output:** 5
    **Explanation:** The longest subsequence of s that makes up a binary number less than or equal to 5 is "00010", as this number is equal to 2 in decimal.
    Note that "00100" and "00101" are also possible, which are equal to 4 and 5 in decimal, respectively.
    The length of this subsequence is 5, so 5 is returned.
    

**Example 2:**
    
    
    **Input:** s = "00101001", k = 1
    **Output:** 6
    **Explanation:** "000001" is the longest subsequence of s that makes up a binary number less than or equal to 1, as this number is equal to 1 in decimal.
    The length of this subsequence is 6, so 6 is returned.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1_test.py`](../../../../../../test/python/dp/lc_2311_longest_binary_subsequence_less_than_or_equal_to_k/Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1_test.py) · [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2_test.py`](../../../../../../test/python/dp/lc_2311_longest_binary_subsequence_less_than_or_equal_to_k/Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2_test.py) · [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach3_test.py`](../../../../../../test/python/dp/lc_2311_longest_binary_subsequence_less_than_or_equal_to_k/Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1.py`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1.py)

```python
class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1:
    def longestSubsequence(self, s: str, k: int) -> int:
        sm = 0
        cnt = 0
        bits = k.bit_length()
        for i, ch in enumerate(s[::-1]):
            if ch == "1":
                if i < bits and sm + (1 << i) <= k:
                    sm += 1 << i
                    cnt += 1
            else:
                cnt += 1
        return cnt
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2.py`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #1.2 - Unwrapped**

**Code #2.1**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #2.2 - Unwrapped**

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/solutions/5301872/)_

```python
class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach2:
    def longestSubsequence(self, s: str, k: int) -> int:
        return (i:=next((i for i in range(len(s)+1) if int(s[~i:],2)>k),len(s)))+s[:-i].count('0')
```

### 🐍 Python 3: Simple Greedy Approach! — [`Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach3.py`](./Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach3.py)

#### 📝 Explanation

**Intuition**

We want as many characters as possible in the subsequence without exceeding `k`. Every `0` can be added freely since it doesn’t increase the value, while each `1` contributes a power of two based on its position among chosen bits. Scanning from the least significant bit (rightmost) inward lets us decide greedily whether including a `1` will keep the running total `≤ k`.

**Approach**

1. Initialize `res` the subsequence length so far and `cur` the current numeric value to 0.
2. Iterate over `s` in reverse so that the first seen bit is the LSB of our subsequence.
3. If the character is ‘0’, increment `res`
4. If it is `1`, check whether adding `1 << res` to `cur` remains `≤ k`.
   * If yes, update `cur += 1 << res` and `res += 1`
   * Otherwise, skip this `1`
5. Return `res`, which is the maximum subsequence length.

**Complexity**

* Time complexity: $O(n)$
* Space complexity: $O(n)$ for the input string and implicit call stack

_Explanation source: [original post](https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/solutions/6885895/)_

```python
class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach3:
    def longestSubsequence(self, s: str, k: int) -> int:
        res = cur = 0
        for c in reversed(s):
            if c == '0': 
                res += 1
            else:
                if cur + (1 << res) <= k:
                    cur += 1 << res
                    res += 1
        return res
```
