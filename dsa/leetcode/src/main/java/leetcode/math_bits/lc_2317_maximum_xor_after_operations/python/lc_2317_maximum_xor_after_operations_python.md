[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2317 — Maximum XOR After Operations (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one operation, select **any** non-negative integer `x` and an index `i`, then **update** `nums[i]` to be equal to `nums[i] AND (nums[i] XOR x)`.

Note that `AND` is the bitwise AND operation and `XOR` is the bitwise XOR operation.

Return _the**maximum** possible bitwise XOR of all elements of _`nums` _after applying the operation**any number** of times_.

**Example 1:**
    
    
    **Input:** nums = [3,2,4,6]
    **Output:** 7
    **Explanation:** Apply the operation with x = 4 and i = 3, num[3] = 6 AND (6 XOR 4) = 6 AND 2 = 2.
    Now, nums = [3, 2, 4, 2] and the bitwise XOR of all the elements = 3 XOR 2 XOR 4 XOR 2 = 7.
    It can be shown that 7 is the maximum possible bitwise XOR.
    Note that other operations may be used to achieve a bitwise XOR of 7.

**Example 2:**
    
    
    **Input:** nums = [1,2,3,9,2]
    **Output:** 11
    **Explanation:** Apply the operation zero times.
    The bitwise XOR of all the elements = 1 XOR 2 XOR 3 XOR 9 XOR 2 = 11.
    It can be shown that 11 is the maximum possible bitwise XOR.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2317_MaximumXorAfterOperations_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2317_maximum_xor_after_operations/Solution2317_MaximumXorAfterOperations_Approach1_test.py) · [`Solution2317_MaximumXorAfterOperations_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2317_maximum_xor_after_operations/Solution2317_MaximumXorAfterOperations_Approach2_test.py)

### 🐍 Python 1: Python. few lines code but a bit more explanation provided. — [`Solution2317_MaximumXorAfterOperations_Approach1.py`](./Solution2317_MaximumXorAfterOperations_Approach1.py)

#### 📝 Explanation

**Intuition**

All bit manupulations tasks with XOR requeres a bit attention.
In this particular, key in in
R = "nums[i] AND (nums[i] XOR x)"
lets' dissolve this expression
1. R cannot be more than nums[i], because of AND
2. nums[i] XOR x, can result in any number

Looking at 2 we can clarify 1 as R can be any number where bit set (=1) on only those positions where nums[1] has them too.

All this lead to solution, XOR between all possible R, is just combination of all numbers where bits set to 1, where combination is logical OR.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-after-operations/solutions/6286526/)_

```python
class Solution2317_MaximumXorAfterOperations_Approach1:
    def maximumXOR(self, nums: List[int]) -> int:
        r = 0
        for n in nums:
            r|=n

        return r
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution2317_MaximumXorAfterOperations_Approach2.py`](./Solution2317_MaximumXorAfterOperations_Approach2.py)

#### 📝 Explanation

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-after-operations/solutions/6065661/)_

```python
class Solution2317_MaximumXorAfterOperations_Approach2:
    def maximumXOR(self, a: List[int]) -> int:
        return reduce(or_,a)
```
