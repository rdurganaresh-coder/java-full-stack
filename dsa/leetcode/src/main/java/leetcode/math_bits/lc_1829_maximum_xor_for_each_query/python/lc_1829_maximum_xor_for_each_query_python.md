[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1829 — Maximum XOR for Each Query (Python)

## 📖 Problem Statement

You are given a **sorted** array `nums` of `n` non-negative integers and an integer `maximumBit`. You want to perform the following query `n` **times** :

  1. Find a non-negative integer `k < 2^maximumBit` such that `nums[0] XOR nums[1] XOR ... XOR nums[nums.length-1] XOR k` is **maximized**. `k` is the answer to the `i^th` query.
  2. Remove the **last** element from the current array `nums`.



Return _an array_ `answer` _, where_`answer[i]`_is the answer to the_`i^th` _query_.

**Example 1:**
    
    
    **Input:** nums = [0,1,1,3], maximumBit = 2
    **Output:** [0,3,2,3]
    **Explanation** : The queries are answered as follows:
    1^st query: nums = [0,1,1,3], k = 0 since 0 XOR 1 XOR 1 XOR 3 XOR 0 = 3.
    2^nd query: nums = [0,1,1], k = 3 since 0 XOR 1 XOR 1 XOR 3 = 3.
    3^rd query: nums = [0,1], k = 2 since 0 XOR 1 XOR 2 = 3.
    4^th query: nums = [0], k = 3 since 0 XOR 3 = 3.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,4,7], maximumBit = 3
    **Output:** [5,2,6,5]
    **Explanation** : The queries are answered as follows:
    1^st query: nums = [2,3,4,7], k = 5 since 2 XOR 3 XOR 4 XOR 7 XOR 5 = 7.
    2^nd query: nums = [2,3,4], k = 2 since 2 XOR 3 XOR 4 XOR 2 = 7.
    3^rd query: nums = [2,3], k = 6 since 2 XOR 3 XOR 6 = 7.
    4^th query: nums = [2], k = 5 since 2 XOR 5 = 7.
    

**Example 3:**
    
    
    **Input:** nums = [0,1,2,2,5,7], maximumBit = 3
    **Output:** [4,3,6,4,6,7]
    

**Constraints:**

  * `nums.length == n`
  * `1 <= n <= 10^5`
  * `1 <= maximumBit <= 20`
  * `0 <= nums[i] < 2^maximumBit`
  * `nums`​​​ is sorted in **ascending** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1829_MaximumXorForEachQuery_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1829_maximum_xor_for_each_query/Solution1829_MaximumXorForEachQuery_Approach1_test.py) · [`Solution1829_MaximumXorForEachQuery_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1829_maximum_xor_for_each_query/Solution1829_MaximumXorForEachQuery_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1829_MaximumXorForEachQuery_Approach1.py`](./Solution1829_MaximumXorForEachQuery_Approach1.py)

```python
class Solution1829_MaximumXorForEachQuery_Approach1:
    def getMaximumXor(self, nums: List[int], maximumBit: int) -> List[int]:
        prefix_xor = [0] * len(nums)
        prefix_xor[0] = nums[0]
        for i in range(1, len(nums)):
            prefix_xor[i] = prefix_xor[i - 1] ^ nums[i]
        ans = [0] * len(nums)

        mask = (1 << maximumBit) - 1

        for i in range(len(nums)):
            # find k to maximize value
            current_xor = prefix_xor[len(prefix_xor) - 1 - i]
            ans[i] = current_xor ^ mask

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1829_MaximumXorForEachQuery_Approach2.py`](./Solution1829_MaximumXorForEachQuery_Approach2.py)

```python
class Solution1829_MaximumXorForEachQuery_Approach2:
    def getMaximumXor(self, nums: List[int], maximumBit: int) -> List[int]:
        xor_product = 0
        for i in range(len(nums)):
            xor_product = xor_product ^ nums[i]
        ans = [0] * len(nums)

        mask = (1 << maximumBit) - 1

        for i in range(len(nums)):
            ans[i] = xor_product ^ mask
            # remove last element
            xor_product = xor_product ^ nums[len(nums) - 1 - i]

        return ans
```
