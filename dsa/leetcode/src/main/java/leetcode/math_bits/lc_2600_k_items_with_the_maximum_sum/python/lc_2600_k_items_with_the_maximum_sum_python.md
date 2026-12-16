[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2600 — K Items With the Maximum Sum (Python)

## 📖 Problem Statement

There is a bag that consists of items, each item has a number `1`, `0`, or `-1` written on it.

You are given four **non-negative** integers `numOnes`, `numZeros`, `numNegOnes`, and `k`.

The bag initially contains:

  * `numOnes` items with `1`s written on them.
  * `numZeroes` items with `0`s written on them.
  * `numNegOnes` items with `-1`s written on them.



We want to pick exactly `k` items among the available items. Return _the**maximum** possible sum of numbers written on the items_.

**Example 1:**
    
    
    **Input:** numOnes = 3, numZeros = 2, numNegOnes = 0, k = 2
    **Output:** 2
    **Explanation:** We have a bag of items with numbers written on them {1, 1, 1, 0, 0}. We take 2 items with 1 written on them and get a sum in a total of 2.
    It can be proven that 2 is the maximum possible sum.
    

**Example 2:**
    
    
    **Input:** numOnes = 3, numZeros = 2, numNegOnes = 0, k = 4
    **Output:** 3
    **Explanation:** We have a bag of items with numbers written on them {1, 1, 1, 0, 0}. We take 3 items with 1 written on them, and 1 item with 0 written on it, and get a sum in a total of 3.
    It can be proven that 3 is the maximum possible sum.
    

**Constraints:**

  * `0 <= numOnes, numZeros, numNegOnes <= 50`
  * `0 <= k <= numOnes + numZeros + numNegOnes`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2600_KItemsWithTheMaximumSum_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2600_k_items_with_the_maximum_sum/Solution2600_KItemsWithTheMaximumSum_Approach1_test.py) · [`Solution2600_KItemsWithTheMaximumSum_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2600_k_items_with_the_maximum_sum/Solution2600_KItemsWithTheMaximumSum_Approach2_test.py)

### 🐍 Python 1: 🌟 Beats 100.00% || Python Two Line 💯🔥 — [`Solution2600_KItemsWithTheMaximumSum_Approach1.py`](./Solution2600_KItemsWithTheMaximumSum_Approach1.py)

#### 📝 Explanation

**Approach**

First i did that concatenated the list
then i used reduce for find the sum of the list within that k range
easy peasy if you don't understand just give this code in chatgpt

_Explanation source: [original post](https://leetcode.com/problems/k-items-with-the-maximum-sum/solutions/6387262/)_

```python
class Solution2600_KItemsWithTheMaximumSum_Approach1:
    def kItemsWithMaximumSum(self, numOnes: int, numZeros: int, numNegOnes: int, k: int) -> int:
        nums = [1] * numOnes + [0] * numZeros + [-1] * numNegOnes
        return reduce(lambda x, y : x + y, nums[:k], 0)
```

### 🐍 Python 2: Simple One Liner Python Solution - Beats 100% — [`Solution2600_KItemsWithTheMaximumSum_Approach2.py`](./Solution2600_KItemsWithTheMaximumSum_Approach2.py)

```python
class Solution2600_KItemsWithTheMaximumSum_Approach2:
    def kItemsWithMaximumSum(self, numOnes: int, numZeros: int, numNegOnes: int, k: int) -> int:
        ans = [1]*numOnes + [0]*numZeros +  [-1]*numNegOnes
        return sum(ans[:k])
```
