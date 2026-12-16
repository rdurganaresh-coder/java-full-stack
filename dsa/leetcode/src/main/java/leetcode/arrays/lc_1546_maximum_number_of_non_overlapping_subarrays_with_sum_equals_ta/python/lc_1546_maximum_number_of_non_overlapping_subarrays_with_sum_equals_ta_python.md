[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1546 — Maximum Number of Non-Overlapping Subarrays With Sum Equals Target (Python)

## 📖 Problem Statement

Given an array `nums` and an integer `target`, return _the maximum number of**non-empty** **non-overlapping** subarrays such that the sum of values in each subarray is equal to_ `target`.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,1,1], target = 2
    **Output:** 2
    **Explanation:** There are 2 non-overlapping subarrays [**1,1** ,1,**1,1**] with sum equals to target(2).
    

**Example 2:**
    
    
    **Input:** nums = [-1,3,5,1,4,2,-9], target = 6
    **Output:** 2
    **Explanation:** There are 3 subarrays with sum equal to 6.
    ([5,1], [4,2], [3,5,1,4,2,-9]) but only the first 2 are non-overlapping.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`
  * `0 <= target <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_test.py`](../../../../../../test/python/arrays/lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta/Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget.py`](./Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1 - One Line**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #1.2 - Unwrapped**

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/solutions/6319804/)_

```python
class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget:
    def maxNonOverlapping(self, a: List[int], t: int) -> int:
        return sum(map(lambda p,q={0}:(p-t in q and not q.clear(),q.add(p))[0],accumulate(a)))
```
