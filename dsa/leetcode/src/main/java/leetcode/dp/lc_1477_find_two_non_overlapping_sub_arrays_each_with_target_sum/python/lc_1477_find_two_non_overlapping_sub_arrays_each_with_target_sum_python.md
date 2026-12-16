[← Back to Dynamic Programming](../../README.md)

# 🧩 #1477 — Find Two Non-overlapping Sub-arrays Each With Target Sum (Python)

## 📖 Problem Statement

You are given an array of integers `arr` and an integer `target`.

You have to find **two non-overlapping sub-arrays** of `arr` each with a sum equal `target`. There can be multiple answers so you have to find an answer where the sum of the lengths of the two sub-arrays is **minimum**.

Return the **minimum** sum of the lengths of the two required sub-arrays, or return `-1` if you cannot find such two sub-arrays.

**Example 1:**
    
    
    **Input:** arr = [3,2,2,4,3], target = 3
    **Output:** 2
    **Explanation:** Only two sub-arrays have sum = 3 ([3] and [3]). The sum of their lengths is 2.
    

**Example 2:**
    
    
    **Input:** arr = [7,3,4,7], target = 7
    **Output:** 2
    **Explanation:** Although we have three non-overlapping sub-arrays of sum = 7 ([7], [3,4] and [7]), but we will choose the first and third sub-arrays as the sum of their lengths is 2.
    

**Example 3:**
    
    
    **Input:** arr = [4,3,2,6,2,3,4], target = 6
    **Output:** -1
    **Explanation:** We have only one sub-array of sum = 6.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 1000`
  * `1 <= target <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1_test.py`](../../../../../../test/python/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1_test.py) · [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2_test.py`](../../../../../../test/python/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2_test.py) · [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3_test.py`](../../../../../../test/python/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1.py`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1.py)

```python
class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1:
    def minSumOfLengths(self, arr: List[int], target: int) -> int:
        pos = {0: -1}
        n = len(arr)
        s = 0
        ans = n + 1
        min_l = n
        for i, x in enumerate(arr):
            s += x
            if s - target in pos:
                j = pos[s - target]
                length = i - j
                ans = min(ans, length + (n if j == -1 else arr[j]))
                min_l = min(min_l, length)
            arr[i] = min_l
            pos[s] = i
        return -1 if ans == n + 1 else ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2.py`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2.py)

```python
class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2:
    def minSumOfLengths(self, arr: List[int], target: int) -> int:
        n, ans, total = len(arr), len(arr) + 1, 0
        dp = [n] * (n + 1)
        left = 0
        for right, x in enumerate(arr):
            total += x
            while total > target:
                total -= arr[left]
                left += 1
            dp[right + 1] = dp[right]
            if total == target:
                ans = min(ans, right - left + 1 + dp[left])
                dp[right + 1] = min(dp[right], right - left + 1)
        return -1 if ans == n + 1 else ans
```

### 🐍 Python 3: God is Great 466 — [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3.py`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/solutions/8525523/)_

```python
class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3:
    def minSumOfLengths(self, arr: List[int], target: int) -> int:




        def get_sub_arrays( arr ):
            lookup = collections.defaultdict(int)
            running_sum = 0
            dp = [float('inf')] * len(arr)

            for i, num in enumerate(arr):
                running_sum += num
                if running_sum == target:
                    dp[i] = i - 0 + 1
                elif running_sum - target in lookup:
                    dp[i] = i - lookup[running_sum - target] + 1
                lookup[running_sum] = i+1
                dp[i] = min( dp[i-1], dp[i] )
            return dp

        dp_left = get_sub_arrays( arr )                     # from front
        dp_right = get_sub_arrays( arr[::-1] )[::-1]        # from backwards

        ans = float('inf')
        for i in range( 1, len(arr) ):
            ans = min( ans, dp_left[i-1] + dp_right[i] )
        return ans if( ans != float('inf') ) else -1
```
