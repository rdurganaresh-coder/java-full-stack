[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2871 — Split Array Into Maximum Number of Subarrays (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of **non-negative** integers.

We define the score of subarray `nums[l..r]` such that `l <= r` as `nums[l] AND nums[l + 1] AND ... AND nums[r]` where **AND** is the bitwise `AND` operation.

Consider splitting the array into one or more subarrays such that the following conditions are satisfied:

  * **E****ach** element of the array belongs to **exactly** one subarray.
  * The sum of scores of the subarrays is the **minimum** possible.



Return _the**maximum** number of subarrays in a split that satisfies the conditions above._

A **subarray** is a contiguous part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,0,2,0,1,2]
    **Output:** 3
    **Explanation:** We can split the array into the following subarrays:
    - [1,0]. The score of this subarray is 1 AND 0 = 0.
    - [2,0]. The score of this subarray is 2 AND 0 = 0.
    - [1,2]. The score of this subarray is 1 AND 2 = 0.
    The sum of scores is 0 + 0 + 0 = 0, which is the minimum possible score that we can obtain.
    It can be shown that we cannot split the array into more than 3 subarrays with a total score of 0. So we return 3.
    

**Example 2:**
    
    
    **Input:** nums = [5,7,1,3]
    **Output:** 1
    **Explanation:** We can split the array into one subarray: [5,7,1,3] with a score of 1, which is the minimum possible score that we can obtain.
    It can be shown that we cannot split the array into more than 1 subarray with a total score of 1. So we return 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2871_SplitArrayIntoMaximumNumberOfSubarrays_test.py`](../../../../../../test/python/math_bits/lc_2871_split_array_into_maximum_number_of_subarrays/Solution2871_SplitArrayIntoMaximumNumberOfSubarrays_test.py)

### 🐍 Python 1: Monotonic Decreasing Function(And) property. All test cases passed. — [`Solution2871_SplitArrayIntoMaximumNumberOfSubarrays.py`](./Solution2871_SplitArrayIntoMaximumNumberOfSubarrays.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem revolves around the property of the Bitwise AND operation. A key observation is that as you perform more AND operations, the result either stays the same or decreases (specifically, more bits become 0). The minimum possible AND sum of an entire array is the bitwise AND of all its elements. To maximize the number of subarrays, we need to find how many times we can achieve this minimum AND sum (which must be 0 for the split to be beneficial) within the array.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initial Check: First, calculate the bitwise AND of the entire array. If the total AND sum is greater than 0, we cannot split the array into multiple subarrays that sum to a smaller value. In this case, the maximum number of subarrays is 1.

2. Greedy Partitioning: If the total AND sum is 0, we aim to find the maximum number of subarrays whose individual AND sum is 0.

3. We traverse the array and maintain a current_and variable.

4. Every time current_and reaches 0, we increment our count and reset current_and to -1 (or the next element) to start a new subarray.

5. Final Result: The count of such subarrays will be our answer.
**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We traverse the array twice (once for the initial check and once for the greedy split).Space complexity

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We only use a few integer variables for the AND sums and the counter.

_Explanation source: [original post](https://leetcode.com/problems/split-array-into-maximum-number-of-subarrays/solutions/7529515/)_

```python
class Solution2871_SplitArrayIntoMaximumNumberOfSubarrays:
    def maxSubarrays(self, nums: List[int]) -> int:
        target=nums[0]
        for i in nums:
            target=target & i

        if target>0:
            return 1
        count=0
        current_and=-1
        for x in nums:
            if current_and==-1:
                current_and=x
            else:
                current_and = current_and & x    

            if current_and==0:
                count+=1
                current_and=-1
        return count
```
