[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3432 — Count Partitions with Even Sum Difference (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n`.

A **partition** is defined as an index `i` where `0 <= i < n - 1`, splitting the array into two **non-empty** subarrays such that:

  * Left subarray contains indices `[0, i]`.
  * Right subarray contains indices `[i + 1, n - 1]`.



Return the number of **partitions** where the **difference** between the **sum** of the left and right subarrays is **even**.

**Example 1:**

**Input:** nums = [10,10,3,7,6]

**Output:** 4

**Explanation:**

The 4 partitions are:

  * `[10]`, `[10, 3, 7, 6]` with a sum difference of `10 - 26 = -16`, which is even.
  * `[10, 10]`, `[3, 7, 6]` with a sum difference of `20 - 16 = 4`, which is even.
  * `[10, 10, 3]`, `[7, 6]` with a sum difference of `23 - 13 = 10`, which is even.
  * `[10, 10, 3, 7]`, `[6]` with a sum difference of `30 - 6 = 24`, which is even.



**Example 2:**

**Input:** nums = [1,2,2]

**Output:** 0

**Explanation:**

No partition results in an even sum difference.

**Example 3:**

**Input:** nums = [2,4,6,8]

**Output:** 3

**Explanation:**

All partitions result in an even sum difference.

**Constraints:**

  * `2 <= n == nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3432_CountPartitionsWithEvenSumDifference_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3432_count_partitions_with_even_sum_difference/Solution3432_CountPartitionsWithEvenSumDifference_Approach1_test.py) · [`Solution3432_CountPartitionsWithEvenSumDifference_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3432_count_partitions_with_even_sum_difference/Solution3432_CountPartitionsWithEvenSumDifference_Approach2_test.py) · [`Solution3432_CountPartitionsWithEvenSumDifference_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3432_count_partitions_with_even_sum_difference/Solution3432_CountPartitionsWithEvenSumDifference_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3432_CountPartitionsWithEvenSumDifference_Approach1.py`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach1.py)

```python
class Solution3432_CountPartitionsWithEvenSumDifference_Approach1:
    def countPartitions(self, nums: List[int]) -> int:
        totalSum = sum(nums)
        return len(nums) - 1 if totalSum % 2 == 0 else 0
```

### 🐍 Python 2: sum 1 line|beats 100% — [`Solution3432_CountPartitionsWithEvenSumDifference_Approach2.py`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
very  easy, look at the parity of the sum.
even $\pm$ even = even
odd  $\pm$ odd  = even
odd  $\pm$ even = odd
**Approach**

<!-- Describe your approach to solving the problem. -->
 if sum is odd, no partition, otherwise  all of them.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n )$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ Py3 0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-partitions-with-even-sum-difference/solutions/7392487/)_

```python
class Solution3432_CountPartitionsWithEvenSumDifference_Approach2:
    def countPartitions(self, nums: List[int]) -> int:
        return len(nums)-1 if (sum(nums)&1)==0 else 0
```

### 🐍 Python 3: Python in really easy way, check total is even or not — [`Solution3432_CountPartitionsWithEvenSumDifference_Approach3.py`](./Solution3432_CountPartitionsWithEvenSumDifference_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Just to check total sum is even or odd, dont need to calculate the prefix sum

**Approach**

<!-- Describe your approach to solving the problem. -->
what we need to calculate after split the array is the difference between the sum of the left and right subarrays

so we know

To check if diff is even, calculate `diff % 2`.
Since `diff = 2 * left_sum - total` , we can write: `(2 * left_sum - total) % 2`.
Using modular arithmetic, the term `(2 * left_sum) % 2` equals 0 because any number multiplied by 2 is always even. Thus, the expression simplifies to: `− total % 2`, this further simplifies to: `total % 2`.

**what is it mean if total is even?**

It means you can cut the each valid position in the array, so the number of partitions is `n - 1`.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

👉🏻 **please vote if you like the post :)**

_Explanation source: [original post](https://leetcode.com/problems/count-partitions-with-even-sum-difference/solutions/6329925/)_

```python
class Solution3432_CountPartitionsWithEvenSumDifference_Approach3:
    def countPartitions(self, nums: List[int]) -> int:
        n = len(nums)
        total = sum(nums)
        if total % 2 == 0:
            return n - 1
        return 0
```
