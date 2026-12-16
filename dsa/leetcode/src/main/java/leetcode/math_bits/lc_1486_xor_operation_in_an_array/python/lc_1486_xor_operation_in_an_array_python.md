[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1486 — XOR Operation in an Array (Python)

## 📖 Problem Statement

You are given an integer `n` and an integer `start`.

Define an array `nums` where `nums[i] = start + 2 * i` (**0-indexed**) and `n == nums.length`.

Return _the bitwise XOR of all elements of_ `nums`.

**Example 1:**
    
    
    **Input:** n = 5, start = 0
    **Output:** 8
    **Explanation:** Array nums is equal to [0, 2, 4, 6, 8] where (0 ^ 2 ^ 4 ^ 6 ^ 8) = 8.
    Where "^" corresponds to bitwise XOR operator.
    

**Example 2:**
    
    
    **Input:** n = 4, start = 3
    **Output:** 8
    **Explanation:** Array nums is equal to [3, 5, 7, 9] where (3 ^ 5 ^ 7 ^ 9) = 8.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= start <= 1000`
  * `n == nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1486_XorOperationInAnArray_test.py`](../../../../../../test/python/math_bits/lc_1486_xor_operation_in_an_array/Solution1486_XorOperationInAnArray_test.py)

### 🐍 Python 1: 🧼 Simple & Clean Solution | 📘 Easy Explanation | ⚡ Efficient & Straightforward | 🥇 Beats 100% — [`Solution1486_XorOperationInAnArray.py`](./Solution1486_XorOperationInAnArray.py)

#### 📝 Explanation

**Intuition**

This problem asks us to create an array where each element follows the pattern `start + 2*i` (forming an arithmetic progression with difference 2), then compute the XOR of all elements. We need to generate the sequence and then apply the XOR operation across all values to get the final result.

**Approach**

We'll use a two-phase approach:
1. **Array generation**: Create an array where `nums[i] = start + 2*i` for i from 0 to n-1
2. **XOR accumulation**: Initialize result with the first element, then XOR with each subsequent element
3. **Sequential processing**: Process elements one by one to build up the final XOR result

The algorithm first builds the arithmetic sequence, then reduces it to a single value using the XOR operation. This approach is straightforward and clearly separates the generation and reduction phases.

**Complexity**

- Time complexity: $$O(n)$$
  We iterate through the array twice: once to generate values and once to compute XOR.

- Space complexity: $$O(n)$$
  We create an auxiliary array to store all n generated values.

_Explanation source: [original post](https://leetcode.com/problems/xor-operation-in-an-array/solutions/7143331/)_

```python
class Solution1486_XorOperationInAnArray(object):
    def xorOperation(self, n, start):
        nums = [0] * n
        for i in range(n):
            nums[i] = start+2*i

        count = nums[0]
        for j in range (1,n):
            count ^= nums[j]
        return count
```
