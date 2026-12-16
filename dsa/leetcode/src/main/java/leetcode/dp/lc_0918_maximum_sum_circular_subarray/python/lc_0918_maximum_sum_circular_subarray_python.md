[← Back to Dynamic Programming](../../README.md)

# 🧩 #918 — Maximum Sum Circular Subarray (Python)

## 📖 Problem Statement

Given a **circular integer array** `nums` of length `n`, return _the maximum possible sum of a non-empty**subarray** of _`nums`.

A **circular array** means the end of the array connects to the beginning of the array. Formally, the next element of `nums[i]` is `nums[(i + 1) % n]` and the previous element of `nums[i]` is `nums[(i - 1 + n) % n]`.

A **subarray** may only include each element of the fixed buffer `nums` at most once. Formally, for a subarray `nums[i], nums[i + 1], ..., nums[j]`, there does not exist `i <= k1`, `k2 <= j` with `k1 % n == k2 % n`.

**Example 1:**
    
    
    **Input:** nums = [1,-2,3,-2]
    **Output:** 3
    **Explanation:** Subarray [3] has maximum sum 3.
    

**Example 2:**
    
    
    **Input:** nums = [5,-3,5]
    **Output:** 10
    **Explanation:** Subarray [5,5] has maximum sum 5 + 5 = 10.
    

**Example 3:**
    
    
    **Input:** nums = [-3,-2,-3]
    **Output:** -2
    **Explanation:** Subarray [-2] has maximum sum -2.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 3 * 10^4`
  * `-3 * 10^4 <= nums[i] <= 3 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0918_MaximumSumCircularSubarray_Approach1_test.py`](../../../../../../test/python/dp/lc_0918_maximum_sum_circular_subarray/Solution0918_MaximumSumCircularSubarray_Approach1_test.py) · [`Solution0918_MaximumSumCircularSubarray_Approach2_test.py`](../../../../../../test/python/dp/lc_0918_maximum_sum_circular_subarray/Solution0918_MaximumSumCircularSubarray_Approach2_test.py) · [`Solution0918_MaximumSumCircularSubarray_Approach3_test.py`](../../../../../../test/python/dp/lc_0918_maximum_sum_circular_subarray/Solution0918_MaximumSumCircularSubarray_Approach3_test.py)

### 🐍 Python 1: Weird Kadane || Explanation With Images ✅ — [`Solution0918_MaximumSumCircularSubarray_Approach1.py`](./Solution0918_MaximumSumCircularSubarray_Approach1.py)

#### 📝 Explanation

**Intuition**

Before you start with this problem, please go and solve this problem: [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/)
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

We will be using Kadane's algorithm. But not the usual way. We need to keep and handle some additional things.

Let's think first, if this wasn't a circular array:

The subarray sum can be found like the image shown above.

When, we found the maximum subarray sum, colored in blue shade. The rest of the white places will give us minimum subarray sum.

Can we think similar intuition for the circular array?

The corner case for the circular array is the above image where maximum subarray sums are splitted. So, for this case, we need the minimum subarray sum.

As we have the minimum subarray sum, we can do `totalSum-minSum` and get the maximum subarray sum from it.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-circular-subarray/solutions/3066636/)_

```python
class Solution0918_MaximumSumCircularSubarray_Approach1:
    def maxSubarraySumCircular(self, nums: List[int]) -> int:
        maxSum = nums[0]
        minSum = nums[0]
        currMaxSum = nums[0]
        currMinSum = nums[0]
        totalSum = nums[0]

        for i in range(1, len(nums)):
            # Kadane's algorithm for maximum sum
            # Either extend previous subarray or start a new one
            currMaxSum = max(currMaxSum + nums[i], nums[i])
            maxSum = max(maxSum, currMaxSum)

            # Kadane's algorithm for minimum sum
            # Either extend previous subarray or start a new one
            currMinSum = min(currMinSum + nums[i], nums[i])
            minSum = min(minSum, currMinSum)

            # Calculate the total sum of all elements
            totalSum += nums[i]

        # The circular sum is the total sum minus the minimum subarray sum
        circularSum = totalSum - minSum

        # Edge case: if all numbers are negative, then maxSum will be negative
        # and circularSum will be 0 (empty subarray), but we need to return the max negative value
        if circularSum == 0:
            return maxSum

        # Return the maximum of the regular subarray sum and the circular subarray sum
        return max(maxSum, circularSum)
```

### 🐍 Python 2: ✅Single Pass Solution | Kadane's Algo | Detailed Explanation✨| Java | Python | C++| — [`Solution0918_MaximumSumCircularSubarray_Approach2.py`](./Solution0918_MaximumSumCircularSubarray_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve the problem of finding the maximum sum of a subarray in a circular array, we need to consider two cases:

1. The maximum subarray is non-circular, i.e., it lies within the bounds of the array. This is a standard Kadane’s algorithm problem.

2. The maximum subarray is circular, which can be computed as:
Total sum of the array - Minimum subarray sum (i.e., removing the minimum subarray will give us the maximum circular subarray sum).

3. We return the maximum of these two cases, unless the entire array is made of negative numbers (where circular sum becomes 0), in which case we just return the result of Kadane’s algorithm.

**🪜 Step-by-Step Explanation**

**🔹 Step 1:** ***Find the Normal Maximum Subarray (Without Wrapping)***
We first solve the problem as if the array is not circular — like a straight line.

To do this, we use a method called Kadane’s Algorithm, which goes through the array and keeps track of the best sum seen so far.

---

**🔹 Step 2:** ***Handle the Circular Case***
Now think about cases where the best sum includes elements from the start and the end of the array.

Here’s the trick:

If we know the total sum of the array

And we find the smallest subarray sum in the middle,

Then the maximum circular sum is:
👉 `total sum - smallest subarray sum`

Because removing the "worst" part (smallest sum) leaves the "best" wrap-around part.

---

**🔹 Step 3:** ***Handle Edge Case – All Numbers Negative***
If all the numbers are negative, then the circular logic doesn’t help.
Why? Because removing the minimum part gives 0, which is not allowed.

So we just return the result from Step 1 (Kadane’s max).

---

**$$✅ Final Return Value$$**

We return the maximum of:

The max subarray `(normal case)`

The circular max `(total sum - min subarray)`

Unless the entire array is negative — then just return the normal max.

---

**🧮 Complexity**

Time Complexity:`O(n)`
We loop through the array only once, doing constant-time operations at each step.

Space Complexity:`O(1)`
We use only a few variables (currMax, currMin, totalSum, etc.), so no extra space proportional to input size.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-circular-subarray/solutions/7003616/)_

```python
class Solution0918_MaximumSumCircularSubarray_Approach2:
    def maxSubarraySumCircular(self, nums):
        curr_min = curr_max = min_sum = max_sum = total_sum = nums[0]

        for i in range(1, len(nums)):
            curr_max = max(nums[i], curr_max + nums[i])
            max_sum = max(max_sum, curr_max)

            curr_min = min(nums[i], curr_min + nums[i])
            min_sum = min(min_sum, curr_min)

            total_sum += nums[i]

        if min_sum == total_sum:
            return max_sum
        return max(max_sum, total_sum - min_sum)
```

### 🐍 Python 3: NeetCode Python — [`Solution0918_MaximumSumCircularSubarray_Approach3.py`](./Solution0918_MaximumSumCircularSubarray_Approach3.py)

```python
class Solution0918_MaximumSumCircularSubarray_Approach3:
    def maxSubarraySumCircular(self, nums: List[int]) -> int:
        globMax, globMin = nums[0], nums[0]
        curMax, curMin = 0, 0
        total = 0
        
        for i, n in enumerate(nums):
            curMax = max(curMax + n, n)
            curMin = min(curMin + n, n)
            total += n
            globMax = max(curMax, globMax)
            globMin = min(curMin, globMin)

        return max(globMax, total - globMin) if globMax > 0 else globMax
```
