[← Back to Binary Search](../../README.md)

# 🧩 #1283 — Find the Smallest Divisor Given a Threshold (Python)

## 📖 Problem Statement

Given an array of integers `nums` and an integer `threshold`, we will choose a positive integer `divisor`, divide all the array by it, and sum the division's result. Find the **smallest** `divisor` such that the result mentioned above is less than or equal to `threshold`.

Each result of the division is rounded to the nearest integer greater than or equal to that element. (For example: `7/3 = 3` and `10/2 = 5`).

The test cases are generated so that there will be an answer.

**Example 1:**
    
    
    **Input:** nums = [1,2,5,9], threshold = 6
    **Output:** 5
    **Explanation:** We can get a sum to 17 (1+2+5+9) if the divisor is 1. 
    If the divisor is 4 we can get a sum of 7 (1+1+2+3) and if the divisor is 5 the sum will be 5 (1+1+1+2). 
    

**Example 2:**
    
    
    **Input:** nums = [44,22,33,11,1], threshold = 5
    **Output:** 44
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 10^6`
  * `nums.length <= threshold <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1283_find_the_smallest_divisor_given_a_threshold/Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach1_test.py) · [`Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1283_find_the_smallest_divisor_given_a_threshold/Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach2_test.py) · [`Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1283_find_the_smallest_divisor_given_a_threshold/Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3_test.py)

### 🐍 Python 1: Python bisect module on lazy list — [`Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach1.py`](./Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach1.py)

#### 📝 Explanation

**Update from Oct 23, 2026**

Python did get a `key` parameter by now:

Or negating the range to avoid all the negations in the sum, which is faster:

Or, negate `d` and map its method, which is even faster:

Same thing with `partial`, a bit slower:

**Original from Dec 08, 2019**

Using the library's binary search function on a lazy fake list (which computes its values on the fly). It tells you whether a given divisor `d` is large enough, and then `bisect_left` finds the smallest large enough one.

I don't think it's a good solution, I just like doing/showing such stuff.

Bit shorter but less clear:

For a really nice one, check out my [Ruby solution](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/discuss/446748/Short-1-liner-Ruby). I wish Python had a function like that as well...

_Explanation source: [original post](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/solutions/447063/)_

```python
class Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach1:
    def smallestDivisor(self, nums: list[int], threshold: int) -> int:
        ok = lambda d: -sum(x // -d for x in nums) <= threshold
        return bisect_left(range(10**6), True, 1, key=ok)
```

### 🐍 Python 2: Understanding The Optimal Way 🚀✅| JAVA 🍵| PYTHON🐍 | C++ ©️| JAVASCRIPT — [`Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach2.py`](./Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach2.py)

#### 📝 Explanation

**Intuition**

> To find the smallest divisor such that the sum of the ceiling divisions of all elements in the array by this divisor is less than or equal to a given threshold, we can use binary search. This approach efficiently narrows down the possible divisors by leveraging the fact that the sum decreases as the divisor increases.

---

**Approach**

> 1. Binary Search Setup: The smallest possible divisor is 1, and the largest possible divisor is the maximum element in the array (since dividing by a larger value than the maximum element will result in a sum equal to the number of elements, which is within the threshold).
> 2. Ceiling Division: For each candidate divisor during the binary search, compute the sum of the ceiling divisions using the formula `(num + divisor - 1) / divisor.`
> 3.  Adjust Search Range: If the sum is within the threshold, check smaller divisors. Otherwise, check larger divisors.
> 4. Termination: The loop ends when the smallest valid divisor is found.

---

**Complexity**

> - `Time complexity: O(nlog max_num)`
> where $$n$$ is the number of elements in the array and $$maxnum$$ is the maximum element. Each binary search step (logarithmic in the range of numbers) involves a linear scan of the array.
> -  ` Space complexity: O(1)`
>  as we use constant extra space.

---

---

**Walkthrough Examples**

> ### Example 1:
> - ***Input***: `nums = [1,2,5,9]`, `threshold = 6`
> - Binary search between 1 and 9. The smallest valid divisor is 5, resulting in a sum of $$1+1+1+2 = 5 ≤ 6.$$
> ### Example 2:
> - ***Input***: `nums = [44,22,33,11,1]`, `threshold = 5`
> - The maximum element is 44. When using 44 as the divisor, each element contributes 1 to the sum, totaling 5, which meets the threshold.

---
**Real-World Examples**

> - Shipping Containers: Determine the smallest container capacity to ship all boxes without exceeding a container count limit.
> - Class Grouping: Find the maximum group size to divide students into groups such that the total number of groups does not exceed a limit.
> - Resource Allocation: Allocate tasks to servers with a capacity limit to ensure the total number of servers used is within a budget.

---

**UpVote Please**

------------

_Explanation source: [original post](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/solutions/6685996/)_

```python
from typing import List

class Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach2:
    def smallestDivisor(self, nums: List[int], threshold: int) -> int:
        max_num = max(nums)
        low, high = 1, max_num

        while low <= high:
            mid = (low + high) // 2
            total = 0
            for num in nums:
                total += (num + mid - 1) // mid  # Ceiling division
                if total > threshold:
                    break
            if total <= threshold:
                high = mid - 1
            else:
                low = mid + 1

        return low
```

### 🐍 Python 3: Donald Binary search — [`Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3.py`](./Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3.py)

```python
class Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3:
    def smallestDivisor(self, nums: list[int], threshold: int) -> int:
        def helper(divisor):
            result = sum((n + divisor - 1) // divisor for n in nums)
            if result>threshold:
                return False
            return True
        left,right = 1,max(nums)
        while left<right:
            mid=left+(right-left)//2
            if helper(mid):
                right = mid
            else:
                left = mid+1
        return left
```
