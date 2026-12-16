[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3010 — Divide an Array Into Subarrays With Minimum Cost I (Python)

## 📖 Problem Statement

You are given an array of integers `nums` of length `n`.

The **cost** of an array is the value of its **first** element. For example, the cost of `[1,2,3]` is `1` while the cost of `[3,4,1]` is `3`.

You need to divide `nums` into `3` **disjoint contiguous** subarrays.

Return _the**minimum** possible **sum** of the cost of these subarrays_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,12]
    **Output:** 6
    **Explanation:** The best possible way to form 3 subarrays is: [1], [2], and [3,12] at a total cost of 1 + 2 + 3 = 6.
    The other possible ways to form 3 subarrays are:
    - [1], [2,3], and [12] at a total cost of 1 + 2 + 12 = 15.
    - [1,2], [3], and [12] at a total cost of 1 + 3 + 12 = 16.
    

**Example 2:**
    
    
    **Input:** nums = [5,4,3]
    **Output:** 12
    **Explanation:** The best possible way to form 3 subarrays is: [5], [4], and [3] at a total cost of 5 + 4 + 3 = 12.
    It can be shown that 12 is the minimum cost achievable.
    

**Example 3:**
    
    
    **Input:** nums = [10,3,1,1]
    **Output:** 12
    **Explanation:** The best possible way to form 3 subarrays is: [10,3], [1], and [1] at a total cost of 10 + 1 + 1 = 12.
    It can be shown that 12 is the minimum cost achievable.
    

**Constraints:**

  * `3 <= n <= 50`
  * `1 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1_test.py) · [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2_test.py) · [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3_test.py`](../../../../../../test/python/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1.py`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1.py)

```python
class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1:
    def minimumCost(self, nums: List[int]) -> int:
        nums[1:] = sorted(nums[1:])
        return sum(nums[:3])
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2.py`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2.py)

```python
class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2:
    def minimumCost(self, nums: List[int]) -> int:
        return nums[0] + sum(nsmallest(2, nums[1:]))
```

### 🐍 Python 3: Loop->nth_element-> nsmallest 1 line|beats 100% — [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3.py`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The 1st element `x0=nums[0]` must be included. Find other 2 smallest elements in `nums[1:]`, say x1, x2; the answer is `x0+x1+x2`
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Let `n=|nums|`
2. if n==3 return `nums[0]+nums[1]+nums[2]` as the special case
3. Initialize `x1=INT_MAX, x2=INT_MAX`
4. Proceed the loop from i=1...(n-1) as follows:

5. the answer is `nums[0]+x1+x2`
6.  2nd C++ uses nth_element which is 2 lines
7. Add Py3 1-liner by using `heapq.nsmallest`
8. For answering the question by @Valay17, add a branchless C++ code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**C++ 2 lines|0ms**

**Py3 1-liner| 2 vers 1 is nsmallest, other uses sorted|both 0ms**

**C++ branchless**

As a response to the question on branchless code.

Use the trick -1 mask as in the video [1513. Number of Substrings With Only 1s](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351052/single-loopbeats-100-by-anwendeng-a9u4/)
**Code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/solutions/7540860/)_

```python
class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3:
    def minimumCost(self, nums: List[int]) -> int:
        return nums[0]+sum(heapq.nsmallest(2, nums[1:]))
```
