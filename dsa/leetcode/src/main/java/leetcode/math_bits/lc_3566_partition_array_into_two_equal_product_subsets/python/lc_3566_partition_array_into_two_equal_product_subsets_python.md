[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3566 — Partition Array into Two Equal Product Subsets (Python)

## 📖 Problem Statement

You are given an integer array `nums` containing **distinct** positive integers and an integer `target`.

Determine if you can partition `nums` into two **non-empty** **disjoint** **subsets** , with each element belonging to **exactly one** subset, such that the product of the elements in each subset is equal to `target`.

Return `true` if such a partition exists and `false` otherwise.

A **subset** of an array is a selection of elements of the array. 

**Example 1:**

**Input:** nums = [3,1,6,8,4], target = 24

**Output:** true

**Explanation:** The subsets `[3, 8]` and `[1, 6, 4]` each have a product of 24. Hence, the output is true.

**Example 2:**

**Input:** nums = [2,5,3,7], target = 15

**Output:** false

**Explanation:** There is no way to partition `nums` into two non-empty disjoint subsets such that both subsets have a product of 15. Hence, the output is false.

**Constraints:**

  * `3 <= nums.length <= 12`
  * `1 <= target <= 10^15`
  * `1 <= nums[i] <= 100`
  * All elements of `nums` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1_test.py) · [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2_test.py) · [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3566_partition_array_into_two_equal_product_subsets/Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3_test.py)

### 🐍 Python 1: Python3 ||  Now Passes 720 || T/S : 99% / 96% — [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1.py`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1.py)

#### 📝 Explanation

*June 12, 2025 addendum*:

*As the two commenters correctly describe below, my original post (link also below), which worked on all the testcases at the time, did fail on  four testcases added subsequently. I've patched my previous attempt. And now it works... well, at least for now.*

___

___

This problem is a mathematics problem masquerading as a coding problem.

 The key is the *distinct* constraint. (The proof by contradiction is left to the interested reader.)

[https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/submissions/1663379899/](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/submissions/1663379899/)

[My first incorrect attempt. The capt regrets his error.](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/submissions/1650848955/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/solutions/6800270/)_

```python
class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1: # June 12, 2025 Revision
    def checkEqualPartitions(self, nums: List[int], target: int) -> bool:

        nums.sort()
        if nums[-1] > target: return False

        accumProd = list(accumulate(nums, mul))
        if accumProd[-1] != target * target: return False

        mid = (len(nums)+1)//2 
        for prod in accumProd[ :mid]:
            if prod > target: return False

        return True
```

### 🐍 Python 2: 🙂 Brute Force Recursion — [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2.py`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2.py)

#### 📝 Explanation

**Intuition**

Brute force recursion to get first subset. If we can find a first subset then the other non-empty subset exists if the total product of nums is target^2.

**Complexity**

- Time complexity: O(2^N) where N = len(nums)
Each index of nums we can either take the value or ignore it. That means there are 2 \* 2 \* ... \* 2 possibilities.
- Space complexity: O(N)
Recursive depth.

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/solutions/6800338/)_

```python
class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2:
    def checkEqualPartitions(self, nums: List[int], target: int) -> bool:
        N = len(nums)

        # Get total product of nums
        totalProd = 1
        for val in nums:
            totalProd *= val

        # There can be two subsets only if target^2 == total product
        if target**2 != totalProd:
            return False

        # Brute force to find any subset that multiplies to target
        def recursion(idx, curProd):
            if idx == N:
                return False

            if curProd == target:
                return True

            for jdx in range(idx+1, N):
                # Take idx
                newProd = curProd * nums[idx]
                if newProd == target:
                    return True
                hasTarget = recursion(jdx, newProd)
                if hasTarget:
                    return True

                # Don't take idx
                hasTarget = recursion(jdx, curProd)
                if hasTarget:
                    return True

            return False

        return recursion(0, 1)
```

### 🐍 Python 3: Brute Force/Backtracking Python — [`Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3.py`](./Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3.py)

#### 📝 Explanation

**Intuition**

Desperation leads to brute force and backtracking. During the contest, I noticed that len(nums) was small which made me think that backtracking was viable at least for an initial solution.

**Approach**

Go through each number and include it in either set1 or set2. We'll keep a running product for each set instead of actually tracking all numbers. If either value every exceeds the target, we return False because there are no fractions or negative numbers that could make the number smaller.

**Complexity**

- Time complexity: O(2^n) for each value we are making a decision on which set to include it in

- Space complexity: O(n) which is the height of the recursion stack

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/solutions/6800275/)_

```python
class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3:
    def checkEqualPartitions(self, nums: List[int], target: int) -> bool:
        def backtrack(i, prod1, prod2):
            if i == len(nums) and prod1 == prod2 == target:
                return True

            if i == len(nums) or prod1 > target or prod2 > target:
                return False

            if nums[i] == 1:
                return backtrack(i + 1, prod1, prod2)

            return backtrack(i + 1, prod1 * nums[i], prod2) or backtrack(i + 1, prod1, prod2 * nums[i])

        return backtrack(0, 1, 1)
```
