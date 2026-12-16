[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3190 — Find Minimum Operations to Make All Elements Divisible by Three (Python)

## 📖 Problem Statement

You are given an integer array `nums`. In one operation, you can add or subtract 1 from **any** element of `nums`.

Return the **minimum** number of operations to make all elements of `nums` divisible by 3.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 3

**Explanation:**

All array elements can be made divisible by 3 using 3 operations:

  * Subtract 1 from 1.
  * Add 1 to 2.
  * Subtract 1 from 4.



**Example 2:**

**Input:** nums = [3,6,9]

**Output:** 0

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1_test.py) · [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2_test.py) · [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1.py`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1.py)

```python
class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1:
    def minimumOperations(self, nums: List[int]) -> int:
        return sum(min(x % 3, 3 - x % 3) for x in nums)
```

### 🐍 Python 2: 1-liner|beats 100% — [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2.py`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very easy.
Just summing the number of `x%3!=0` for x in nums
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use `std::accumulate`
2. the anonymous lambda function is given by

3. 2nd approach uses `std::count_if`
4. Add Python code
5. Use  `filter` to implement Python 2nd 1-liner
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Code || C++ Py3 0ms**

**Code count_if|0ms**

**Python using filter|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/solutions/7365657/)_

```python
class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2:
    def minimumOperations(self, nums: List[int]) -> int:
        return sum(x%3!=0 for x in nums)
```

### 🐍 Python 3: Python 3 || 1 line, x mod 3  || T/S: 98% / 81% — [`Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3.py`](./Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3.py)

#### 📝 Explanation

Here's the intuition:
- Each integer is, at most, one move from being divisible by 3.

- Thus, this problem is equivalent to: *Count the elements  num for which num mod 3 is not zero.*

[https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/submissions/1836356024/](https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/submissions/1836356024/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/solutions/5353220/)_

```python
class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3:
    def minimumOperations(self, nums: List[int]) -> int:

        return sum(map(lambda x: bool(x %3), nums))
```
