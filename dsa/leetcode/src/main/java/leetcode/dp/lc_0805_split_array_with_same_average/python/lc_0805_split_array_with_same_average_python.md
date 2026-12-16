[← Back to Dynamic Programming](../../README.md)

# 🧩 #805 — Split Array With Same Average (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

You should move each element of `nums` into one of the two arrays `A` and `B` such that `A` and `B` are non-empty, and `average(A) == average(B)`.

Return `true` if it is possible to achieve that and `false` otherwise.

**Note** that for an array `arr`, `average(arr)` is the sum of all the elements of `arr` over the length of `arr`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7,8]
    **Output:** true
    **Explanation:** We can split the array into [1,4,5,8] and [2,3,6,7], and both of them have an average of 4.5.
    

**Example 2:**
    
    
    **Input:** nums = [3,1]
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 30`
  * `0 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0805_SplitArrayWithSameAverage_test.py`](../../../../../../test/python/dp/lc_0805_split_array_with_same_average/Solution0805_SplitArrayWithSameAverage_test.py)

### 🐍 Python 1: Average-Based Subset Search | DFS + Memoization | Easy to Understand — [`Solution0805_SplitArrayWithSameAverage.py`](./Solution0805_SplitArrayWithSameAverage.py)

#### 📝 Explanation

**Intuition**

To split the array into two non-empty parts with the same average, we need to find a subset A such that its average equals the average of the entire array. Let total_sum be the sum of all elements and n be the length of the array.

sum(A) / k = total_sum / n  =>  sum(A) = k * total_sum / n

This means that for a subset of size k to have the same average as the whole array, the subset's sum must be exactly k * total_sum / n. This condition must hold for any valid split.

Consider nums = [1, 2, 3, 4, 5, 6, 7, 8]
Here, n = 8, total_sum = 36, and the average is 36 / 8 = 4.5.

Now, suppose we try a subset A of size k = 4:
We want: sum(A) = 4 * 4.5 = 18

So we need to find a subset of size 4 whose sum is exactly 18.

**Approach**

We iterate over all possible subset sizes k from 1 to n // 2, since any larger subset would leave the complement too small. For each k, we check whether (k * total_sum) % n == 0. If it's not divisible, skip — such a subset sum can't be an integer.

If divisible, we calculate the required target sum and use a recursive DFS with memoization (@lru_cache) to search for a subset of size k that adds up to target. We either:

Include the current number and reduce k and target, or Skip the current number and try the next. If such a subset is found, we return True. If no valid configuration is found across all k, we return False.

**Complexity**

- Time complexity:
- O(n^3) in the worst case due to recursive calls on i, k, and target, but memoization significantly prunes the search space.

- Space complexity:
- O(n^2*total_sum) for the memoization cache storing results of subproblems based on index, subset size, and remaining target sum.

_Explanation source: [original post](https://leetcode.com/problems/split-array-with-same-average/solutions/6720943/)_

```python
class Solution0805_SplitArrayWithSameAverage:
    def splitArraySameAverage(self, nums: List[int]) -> bool:

        from functools import lru_cache

        total_sum = sum(nums)
        nums.sort()
        n = len(nums)

        @lru_cache(None)
        def dfs(i,k,target):

            if k==0:
                return target==0

            if i==n or target<0 or k<0 :
                return False

            return dfs(i + 1, k - 1, target - nums[i]) or dfs(i + 1, k, target)


        for k in range(1,n//2+1): 
            if k*(total_sum)%n==0:
                target = k*(total_sum)//n
                if dfs(0,k,target):
                    return (True)


        return False
```
