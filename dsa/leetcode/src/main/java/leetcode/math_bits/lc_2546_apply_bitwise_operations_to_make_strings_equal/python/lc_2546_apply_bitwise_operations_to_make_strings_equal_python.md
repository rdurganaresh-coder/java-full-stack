[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2546 — Apply Bitwise Operations to Make Strings Equal (Python)

## 📖 Problem Statement

You are given two **0-indexed binary** strings `s` and `target` of the same length `n`. You can do the following operation on `s` **any** number of times:

  * Choose two **different** indices `i` and `j` where `0 <= i, j < n`.
  * Simultaneously, replace `s[i]` with (`s[i]` **OR** `s[j]`) and `s[j]` with (`s[i]` **XOR** `s[j]`).



For example, if `s = "0110"`, you can choose `i = 0` and `j = 2`, then simultaneously replace `s[0]` with (`s[0]` **OR** `s[2]` = `0` **OR** `1` = `1`), and `s[2]` with (`s[0]` **XOR** `s[2]` = `0` **XOR** `1` = `1`), so we will have `s = "1110"`.

Return `true` _if you can make the string_`s` _equal to_`target` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "1010", target = "0110"
    **Output:** true
    **Explanation:** We can do the following operations:
    - Choose i = 2 and j = 0. We have now s = "**_0_** 0** _1_** 0".
    - Choose i = 2 and j = 1. We have now s = "0** _11_** 0".
    Since we can make s equal to target, we return true.
    

**Example 2:**
    
    
    **Input:** s = "11", target = "00"
    **Output:** false
    **Explanation:** It is not possible to make s equal to target with any number of operations.
    

**Constraints:**

  * `n == s.length == target.length`
  * `2 <= n <= 10^5`
  * `s` and `target` consist of only the digits `0` and `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2546_apply_bitwise_operations_to_make_strings_equal/Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1_test.py) · [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2546_apply_bitwise_operations_to_make_strings_equal/Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach2_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1.py`](./Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1.py)

#### 📝 Explanation

**Code #1**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

**Code #2**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

**Code #3**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

[Ref](https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/solutions/3083831/javacpython-1-line-check-1-by-lee215)

<!--
**Code #4**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

-->

_Explanation source: [original post](https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/solutions/8377780/)_

```python
class Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1:
    def makeStringsEqual(self, s: str, t: str) -> bool:
        return ('1' in s)==('1' in t)
```

### 🐍 Python 2: [Python3/Golang/Rust] Count one — [`Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach2.py`](./Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach2.py)

#### 📝 Explanation

We have to check if one of the strings contains 1 and the other does not, and vice versa. If both have it, then we can bring our string s equal to the target.

_Explanation source: [original post](https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/solutions/3086163/)_

```python
class Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach2:
    def makeStringsEqual(self, s: str, target: str) -> bool:
        return '1' in s and '1' in target or '1' not in target and '1' not in s
```
