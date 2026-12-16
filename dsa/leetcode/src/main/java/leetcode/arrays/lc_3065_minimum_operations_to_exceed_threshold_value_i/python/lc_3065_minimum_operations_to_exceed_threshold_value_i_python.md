[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3065 — Minimum Operations to Exceed Threshold Value I (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, and an integer `k`.

In one operation, you can remove one occurrence of the smallest element of `nums`.

Return _the**minimum** number of operations needed so that all elements of the array are greater than or equal to_ `k`.

**Example 1:**
    
    
    **Input:** nums = [2,11,10,1,3], k = 10
    **Output:** 3
    **Explanation:** After one operation, nums becomes equal to [2, 11, 10, 3].
    After two operations, nums becomes equal to [11, 10, 3].
    After three operations, nums becomes equal to [11, 10].
    At this stage, all the elements of nums are greater than or equal to 10 so we can stop.
    It can be shown that 3 is the minimum number of operations needed so that all elements of the array are greater than or equal to 10.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,4,9], k = 1
    **Output:** 0
    **Explanation:** All elements of the array are greater than or equal to 1 so we do not need to apply any operations on nums.

**Example 3:**
    
    
    **Input:** nums = [1,1,2,4,9], k = 9
    **Output:** 4
    **Explanation:** only a single element of nums is greater than or equal to 9 so we need to apply the operations 4 times on nums.
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`
  * The input is generated such that there is at least one index `i` such that `nums[i] >= k`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1_test.py) · [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2_test.py) · [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3_test.py`](../../../../../../test/python/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3_test.py)

### 🐍 Python 1:  ✅💯🔥Simple Code📌🚀| 🔥✔️Easy to understand🎯 | 🎓🧠Beginner friendly🔥 — [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1.py`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem requires us to remove occurrences of the smallest elements from the array until all elements become greater than or equal to k.

**Approach**

1. Initialize a variable count to calculate no of possible numbers.
2. Iterate through the nums and increment count if the current number is greater than the k.
3. Return k.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/solutions/6417131/)_

```python
class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1:
    def minOperations(self, nums, k):
        count = 0
        for num in nums:
            if num < k:
                count += 1
        return count
```

### 🐍 Python 2: 😼 O(n) Direct Counting; Beginner Friendly; Brute Force, Sorting; Java | Python | Javascript | C++ — [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2.py`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2.py)

#### 📝 Explanation

**Contents**

- [#1 Brute Force Simulation](#1-brute-force-simulation)
    - [Idea 1](#idea-1)
- [#2 Sort Approach](#2-sort-approach)
    - [Idea 2](#idea-2)
- [#3 Direct Counting](#3-direct-counting)

**Some Notes**

Every operation removes the current smallest element, and we stop the moment everything left is >= k. This means the set of removed elements is always exactly the elements smaller than k, regardless of the order they're removed in. That observation is what lets us collapse the problem down to a single pass.

Note, that we do not need to return the new array, only the operations need to be done, which makes the solution a bit easier. (See Idea 2)

**1 Brute Force Simulation**

Mirrors the problem statement literally. Repeatedly find the current smallest remaining element, mark it removed, and count. Stop once the smallest remaining element is `>= k`.

- **Time Complexity:** O(n^2)
- **Space Complexity:** O(n)

**Idea 1**

Scanning for the minimum from scratch on every removal is wasteful. If we sort the array once up front, every element smaller than `k` ends up bunched at the front. The index of the first element `>= k` is then exactly the count of elements we would have removed.

**2 Sort Approach**

- **Time Complexity:** O(n log n)
- **Space Complexity:** O(log n) to O(n), depending on the sort implementation

**Idea 2**

We only ever use the sort to find *how many* elements are below `k`, we never actually need them in order. That means sorting is unnecessary work. A single linear pass checking `nums[i] < k` gives the same count directly.

**3 Direct Counting**

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

**IF YOU'VE READ SO FAR PLEASE UPVOTE**

_Please I need a job_

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/solutions/8451660/)_

```python
class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2:
    def minOperations(self, nums, k):
        # Intuition: repeatedly remove the current smallest element until all remaining are >= k
        removed = [False] * len(nums)
        count = 0

        while True:
            minIdx = -1
            for i in range(len(nums)):
                if removed[i]:
                    continue
                if minIdx == -1 or nums[i] < nums[minIdx]:
                    minIdx = i
            if nums[minIdx] >= k:
                break
            removed[minIdx] = True
            count += 1

        return count
```

### 🐍 Python 3: Easy to understand || Python || 0 ms — [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3.py`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/solutions/8095370/)_

```python
class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3:
    def minOperations(self, nums: List[int], k: int) -> int:
        nums.sort()
        for i in range(len(nums)):
            if nums[i]>=k:
                return i
        return 0
```
