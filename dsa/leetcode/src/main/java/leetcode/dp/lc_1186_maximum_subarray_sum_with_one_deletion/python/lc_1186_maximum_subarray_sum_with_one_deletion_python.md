[← Back to Dynamic Programming](../../README.md)

# 🧩 #1186 — Maximum Subarray Sum with One Deletion (Python)

## 📖 Problem Statement

Given an array of integers, return the maximum sum for a **non-empty** subarray (contiguous elements) with at most one element deletion. In other words, you want to choose a subarray and optionally delete one element from it so that there is still at least one element left and the sum of the remaining elements is maximum possible.

Note that the subarray needs to be **non-empty** after deleting one element.

**Example 1:**
    
    
    **Input:** arr = [1,-2,0,3]
    **Output:** 4
    **Explanation:** Because we can choose [1, -2, 0, 3] and drop -2, thus the subarray [1, 0, 3] becomes the maximum value.

**Example 2:**
    
    
    **Input:** arr = [1,-2,-2,3]
    **Output:** 3
    **Explanation:** We just choose [3] and it's the maximum sum.
    

**Example 3:**
    
    
    **Input:** arr = [-1,-1,-1,-1]
    **Output:** -1
    **Explanation:** The final subarray needs to be non-empty. You can't choose [-1] and delete -1 from it, then get an empty subarray to make the sum equals to 0.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `-10^4 <= arr[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1186_MaximumSubarraySumWithOneDeletion_test.py`](../../../../../../test/python/dp/lc_1186_maximum_subarray_sum_with_one_deletion/Solution1186_MaximumSubarraySumWithOneDeletion_test.py)

### 🐍 Python 1: 🚀 Kadane's Algorithm | Easy Explanation | Java | Python | JS | C++| O(N) Time & O(1) Space — [`Solution1186_MaximumSubarraySumWithOneDeletion.py`](./Solution1186_MaximumSubarraySumWithOneDeletion.py)

#### 📝 Explanation

**Intuition 🧠**

The problem is a variation of the classic **Kadane’s Algorithm**. The twist is that we are allowed to "delete" at most one element to maximize the sum.

Imagine you have a **"Deletion Ticket."** At any index $i$, you have two states:
1. **State A (**`maxNoDelete`**)**: You haven't used your ticket yet. You are doing a standard Kadane's sum.
2. **State B (**`maxOneDelete`**)**: You have already used your ticket (either in the past or exactly at this index).

The goal is to transition between these states while keeping the sum as high as possible.

**Approach🚶**

We iterate through the array once and maintain two variables representing our states:
1. `maxNoDelete`: The max sum ending at $i$ without any deletions.
   -  *Decision*: Either extend the previous sum or start fresh at $arr[i]$.
   - `maxNoDelete = Math.max(maxNoDelete + arr[i], arr[i])`

2. `maxOneDelete`: The max sum ending at $i$ with exactly one deletion.

   - **Option 1 (Keep current):** You already used the deletion ticket earlier. To stay in this state, you must add the current `arr[i]`.

   - **Option 2 (Delete current):** You use your deletion ticket right now on `arr[i]`. This means your sum is simply whatever the max sum was at $i-1$ without any deletions (`prevMaxNoDelete`).
   - `maxOneDelete = Math.max(maxOneDelete + arr[i], prevMaxNoDelete)`
**Complexity**

- Time complexity:
$O(N)$ — We traverse the array exactly once.

- Space complexity:
$O(1)$ — We only use three variables to track state, regardless of array size.

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/solutions/7468607/)_

```python
class Solution1186_MaximumSubarraySumWithOneDeletion:
    def maximumSum(self, arr: list[int]) -> int:
        n = len(arr)
        if n == 1:
            return arr[0]

        # max_no_delete: Max sum ending at i without any deletions (Kadane's).
        max_no_delete = arr[0]

        # max_one_delete: Max sum ending at i with exactly one deletion.
        max_one_delete = arr[0]
        result = arr[0]

        for i in range(1, n):
            prev_no_delete = max_no_delete

            # Standard Kadane: extend previous or start new.
            max_no_delete = max(max_no_delete + arr[i], arr[i])

            # One-deletion logic:
            # 1. Use existing deletion and keep current element.
            # 2. Skip current element (use prev_no_delete).
            max_one_delete = max(max_one_delete + arr[i], prev_no_delete)

            result = max(result, max_no_delete, max_one_delete)

        return result
```
