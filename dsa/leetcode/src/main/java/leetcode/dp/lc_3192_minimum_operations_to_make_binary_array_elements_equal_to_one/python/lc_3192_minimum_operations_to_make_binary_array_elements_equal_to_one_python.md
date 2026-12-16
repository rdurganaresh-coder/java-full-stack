[← Back to Dynamic Programming](../../README.md)

# 🧩 #3192 — Minimum Operations to Make Binary Array Elements Equal to One II (Python)

## 📖 Problem Statement

You are given a binary array `nums`.

You can do the following operation on the array **any** number of times (possibly zero):

  * Choose **any** index `i` from the array and **flip** **all** the elements from index `i` to the end of the array.



**Flipping** an element means changing its value from 0 to 1, and from 1 to 0.

Return the **minimum** number of operations required to make all elements in `nums` equal to 1.

**Example 1:**

**Input:** nums = [0,1,1,0,1]

**Output:** 4

**Explanation:**  
We can do the following operations:

  * Choose the index `i = 1`. The resulting array will be `nums = [0,_**0**_ ,_**0**_ ,_**1**_ ,_**0**_]`.
  * Choose the index `i = 0`. The resulting array will be `nums = [_**1**_ ,_**1**_ ,_**1**_ ,_**0**_ ,_**1**_]`.
  * Choose the index `i = 4`. The resulting array will be `nums = [1,1,1,0,_**0**_]`.
  * Choose the index `i = 3`. The resulting array will be `nums = [1,1,1,_**1**_ ,_**1**_]`.



**Example 2:**

**Input:** nums = [1,0,0,0]

**Output:** 1

**Explanation:**  
We can do the following operation:

  * Choose the index `i = 1`. The resulting array will be `nums = [1,_**1**_ ,_**1**_ ,_**1**_]`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_test.py`](../../../../../../test/python/dp/lc_3192_minimum_operations_to_make_binary_array_elements_equal_to_one/Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_test.py)

### 🐍 Python 1: greedy — [`Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi.py`](./Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi.py)

#### 📝 Explanation

**Intution**

- The algorithm minimizes operations by toggling elements only when necessary (when flips is odd), ensuring each operation moves towards the goal of making all elements 1 efficiently.

**Approach**

You're going left to right. At first you realize that you must flip `0->1` at each step or you won't have continuous `111...` sequence (no decisions, you're forced for all 0).
Flipping [i]'s `0->1` also flips the suffix.
If you do it in a brute force way, you'll need n^2 ops.
In order to optimize it, instead of flipping suffix, you can remember flipped/not flipped state after each `0->1`.
Now more observations:

which is the same as:

or even/odd counting
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-ii/solutions/5352862/)_

```python
class Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        i = 0
        flips = 0

        while i < n:
            nums[i] = 1 - nums[i] if flips % 2 == 1 else nums[i]

            if nums[i] == 0:
                flips += 1

            i += 1

        return flips
```
