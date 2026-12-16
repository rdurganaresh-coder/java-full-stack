[← Back to Dynamic Programming](../../README.md)

# 🧩 #698 — Partition to K Equal Sum Subsets (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return `true` if it is possible to divide this array into `k` non-empty subsets whose sums are all equal.

**Example 1:**
    
    
    **Input:** nums = [4,3,2,3,5,2,1], k = 4
    **Output:** true
    **Explanation:** It is possible to divide it into 4 subsets (5), (1, 4), (2,3), (2,3) with equal sums.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 3
    **Output:** false
    

**Constraints:**

  * `1 <= k <= nums.length <= 16`
  * `1 <= nums[i] <= 10^4`
  * The frequency of each element is in the range `[1, 4]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0698_PartitionToKEqualSumSubsets_Approach1_test.py`](../../../../../../test/python/dp/lc_0698_partition_to_k_equal_sum_subsets/Solution0698_PartitionToKEqualSumSubsets_Approach1_test.py) · [`Solution0698_PartitionToKEqualSumSubsets_Approach2_test.py`](../../../../../../test/python/dp/lc_0698_partition_to_k_equal_sum_subsets/Solution0698_PartitionToKEqualSumSubsets_Approach2_test.py)

### 🐍 Python 1: Python3 | Dynamic Programming | Recursive Memoization🔥🔥🔥 — [`Solution0698_PartitionToKEqualSumSubsets_Approach1.py`](./Solution0698_PartitionToKEqualSumSubsets_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this question with recursive memoization.

We immediately check before the recursive function whether the total sum of `nums` is divisible by `k`, because we only proceed if that is true.

For our recursive function, we have two base cases:
1. We have used all of the values in `nums` granting us a true.
2. We have created on subset and it is time to move on the next one.

Otherwise, we iterate through the list and recursive check values that haven't been used yet. If the new value plus our current sum is less or equal to target and the recursive function of that returns true, we can return true. If that fails, we return false.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(k*2^n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n*2^n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL TO YOU**

_Explanation source: [original post](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/solutions/7434156/)_

```python
class Solution0698_PartitionToKEqualSumSubsets_Approach1:
    def canPartitionKSubsets(self, nums: List[int], k: int) -> bool:
        total = sum(nums)
        if total % k != 0:
            return False
        n = len(nums)
        target = total // k

        def dp(curr, used, memo):
            if used == (1 << n) - 1:
                return True

            if curr == target:
                return dp(0, used, memo)

            if (curr, used) not in memo:
                for i in range(n):
                    if not (used & (1 << i)):
                        if curr + nums[i] <= target and dp(curr + nums[i], used | (1 << i), memo):
                            memo[(curr, used)] = True
                            return True
                    memo[(curr, used)] = False
            return memo[(curr, used)]
        return dp(0, 0, {})
```

### 🐍 Python 2: NeetCode Python — [`Solution0698_PartitionToKEqualSumSubsets_Approach2.py`](./Solution0698_PartitionToKEqualSumSubsets_Approach2.py)

```python
class Solution0698_PartitionToKEqualSumSubsets_Approach2(object):
    def canPartitionKSubsets(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: bool
        """

        if sum(nums) % k != 0:
            return False

        nums.sort(reverse = True)
        target = sum(nums) / k
        visited= set()

        def backtrack(idx, count, currSum):
            if count == k:
                return True

            if target == currSum:
                return backtrack(0, count + 1, 0)

            for i in range(idx, len(nums)):
                
                # skip duplicates if last same number was skipped
                if i > 0 and (i - 1) not in visited and nums[i] == nums[i - 1]:
                    continue

                if i in visited or currSum + nums[i] > target:
                    continue

                visited.add(i)

                if backtrack(i + 1, count, currSum + nums[i]):
                    return True
                
                visited.remove(i)

            return False


        return backtrack(0, 0, 0)
```
