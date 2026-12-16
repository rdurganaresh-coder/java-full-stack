[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3226 — Number of Bit Changes to Make Two Integers Equal (Python)

## 📖 Problem Statement

You are given two positive integers `n` and `k`.

You can choose **any** bit in the **binary representation** of `n` that is equal to 1 and change it to 0.

Return the _number of changes_ needed to make `n` equal to `k`. If it is impossible, return -1.

**Example 1:**

**Input:** n = 13, k = 4

**Output:** 2

**Explanation:**  
Initially, the binary representations of `n` and `k` are `n = (1101)_2` and `k = (0100)_2`.  
We can change the first and fourth bits of `n`. The resulting integer is `n = (_**0**_ 10 _**0**_)_2 = k`.

**Example 2:**

**Input:** n = 21, k = 21

**Output:** 0

**Explanation:**  
`n` and `k` are already equal, so no changes are needed.

**Example 3:**

**Input:** n = 14, k = 13

**Output:** -1

**Explanation:**  
It is not possible to make `n` equal to `k`.

**Constraints:**

  * `1 <= n, k <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual_test.py`](../../../../../../test/python/math_bits/lc_3226_number_of_bit_changes_to_make_two_integers_equal/Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual_test.py)

### 🐍 Python 1: Easy-Peasy O(1) ✅bit-manipulation✅ — [`Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual.py`](./Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
i_th bit set in 'k' but not set in 'n' then return -1

otherwise return  __builtin_popcount(n^k)

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-bit-changes-to-make-two-integers-equal/solutions/6651405/)_

```python
class Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual:
    def minChanges(self, n: int, k: int) -> int:
        for i in range(21):
            if k & (1 << i):
                if not (n & (1 << i)):
                    return -1
        return bin(n ^ k).count('1')
```
