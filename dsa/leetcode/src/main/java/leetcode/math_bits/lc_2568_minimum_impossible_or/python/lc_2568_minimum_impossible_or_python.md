[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2568 — Minimum Impossible OR (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

We say that an integer x is **expressible** from `nums` if there exist some integers `0 <= index_1 < index_2 < ... < index_k < nums.length` for which `nums[index_1] | nums[index_2] | ... | nums[index_k] = x`. In other words, an integer is expressible if it can be written as the bitwise OR of some subsequence of `nums`.

Return _the minimum**positive non-zero integer** that is not __expressible from_`nums`.

**Example 1:**
    
    
    **Input:** nums = [2,1]
    **Output:** 4
    **Explanation:** 1 and 2 are already present in the array. We know that 3 is expressible, since nums[0] | nums[1] = 2 | 1 = 3. Since 4 is not expressible, we return 4.
    

**Example 2:**
    
    
    **Input:** nums = [5,3,2]
    **Output:** 1
    **Explanation:** We can show that 1 is the smallest number that is not expressible.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2568_MinimumImpossibleOr_test.py`](../../../../../../test/python/math_bits/lc_2568_minimum_impossible_or/Solution2568_MinimumImpossibleOr_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution2568_MinimumImpossibleOr.py`](./Solution2568_MinimumImpossibleOr.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1**

Time complexity: $$O(31*n)$$. Space complexity: $$O(1)$$.

**Code #2**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #3**

Time complexity: $$O(n)$$. Space complexity: $$O(31)$$.

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/minimum-impossible-or/solutions/6068590/)_

```python
class Solution2568_MinimumImpossibleOr:
    def minImpossibleOR(self, a: List[int]) -> int:
        return next(1<<i for i in range(31) if 1<<i not in a)
```
