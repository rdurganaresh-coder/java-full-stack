[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #334 — Increasing Triplet Subsequence (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Return `true` _if there exists a triple of indices_`(i, j, k)`_such that_`i < j < k` _and_`nums[i] < nums[j] < nums[k]`. If no such indices exists, return `false`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** true
    **Explanation:** Any triplet where i < j < k is valid.
    

**Example 2:**
    
    
    **Input:** nums = [5,4,3,2,1]
    **Output:** false
    **Explanation:** No triplet exists.
    

**Example 3:**
    
    
    **Input:** nums = [2,1,5,0,4,6]
    **Output:** true
    **Explanation:** One of the valid triplet is (1, 4, 5), because nums[1] == 1 < nums[4] == 4 < nums[5] == 6.
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^5`
  * `-2^31 <= nums[i] <= 2^31 - 1`



**Follow up:** Could you implement a solution that runs in `O(n)` time complexity and `O(1)` space complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0334_IncreasingTripletSubsequence_Approach1_test.py`](../../../../../../test/python/arrays/lc_0334_increasing_triplet_subsequence/Solution0334_IncreasingTripletSubsequence_Approach1_test.py) · [`Solution0334_IncreasingTripletSubsequence_Approach2_test.py`](../../../../../../test/python/arrays/lc_0334_increasing_triplet_subsequence/Solution0334_IncreasingTripletSubsequence_Approach2_test.py)

### 🐍 Python 1: ✅ Beats 100% | |  Easy to understand ✅ — [`Solution0334_IncreasingTripletSubsequence_Approach1.py`](./Solution0334_IncreasingTripletSubsequence_Approach1.py)

#### 📝 Explanation

***Beats 100%***

---

<!-- Describe your first thoughts on how to solve this problem. -->

---

**Please do upvote**

_Explanation source: [original post](https://leetcode.com/problems/increasing-triplet-subsequence/solutions/6248284/)_

```python
class Solution0334_IncreasingTripletSubsequence_Approach1:
    def increasingTriplet(self, nums):
        first = float('inf')
        second = float('inf')
        for n in nums:
            if n <= first:
                first = n
            elif n <= second:
                second = n
            else:
                return True
        return False
```

### 🐍 Python 2: NeetCode Python — [`Solution0334_IncreasingTripletSubsequence_Approach2.py`](./Solution0334_IncreasingTripletSubsequence_Approach2.py)

```python
class Solution0334_IncreasingTripletSubsequence_Approach2:
    def increasingTriplet(self, nums: List[int]) -> bool:
        first = float('inf')  # Initialize first to positive infinity
        second = float('inf')  # Initialize second to positive infinity
        
        for num in nums:
            if num <= first:
                first = num  # Update first if num is smaller or equal
            elif num <= second:
                second = num  # Update second if num is smaller or equal
            else:
                return True  # We found a triplet: first < second < num
        
        return False  # No triplet exists
```
