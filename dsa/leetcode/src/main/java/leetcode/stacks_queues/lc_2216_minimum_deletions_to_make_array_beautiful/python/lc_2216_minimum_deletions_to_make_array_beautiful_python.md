[← Back to Stacks & Queues](../../README.md)

# 🧩 #2216 — Minimum Deletions to Make Array Beautiful (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. The array `nums` is **beautiful** if:

  * `nums.length` is even.
  * `nums[i] != nums[i + 1]` for all `i % 2 == 0`.



Note that an empty array is considered beautiful.

You can delete any number of elements from `nums`. When you delete an element, all the elements to the right of the deleted element will be **shifted one unit to the left** to fill the gap created and all the elements to the left of the deleted element will remain **unchanged**.

Return _the**minimum** number of elements to delete from _`nums` _to make it_ _beautiful._

**Example 1:**
    
    
    **Input:** nums = [1,1,2,3,5]
    **Output:** 1
    **Explanation:** You can delete either nums[0] or nums[1] to make nums = [1,2,3,5] which is beautiful. It can be proven you need at least 1 deletion to make nums beautiful.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,2,3,3]
    **Output:** 2
    **Explanation:** You can delete nums[0] and nums[5] to make nums = [1,2,2,3] which is beautiful. It can be proven you need at least 2 deletions to make nums beautiful.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2216_minimum_deletions_to_make_array_beautiful/Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1_test.py) · [`Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2216_minimum_deletions_to_make_array_beautiful/Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach2_test.py)

### 🐍 Python 1: 🔁✨ "Minimum Deletions to Make Array Beautiful" ✨🔁 || C++ || JAVA || PYTHON — [`Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1.py`](./Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1.py)

#### 📝 Explanation

**Intuition**

The array is considered beautiful if:

Its length is even.

For every even index i, nums[i] != nums[i+1]

So, the idea is to simulate the valid array construction. We'll either:

Push valid elements to a stack.

Or count deletions when a condition fails.

**Approach**

Use a stack to maintain the resulting array.

Traverse the input:

If stack size is even → we can push any element.

If stack size is odd → push only if nums[i] != stack.top(), else count deletion.

After traversal, if stack size is odd → one more deletion needed.

**Complexity**

Time complexity: O(n)
Space complexity: O(n) for the stack

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/solutions/7026941/)_

```python
class Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1:
    def minDeletion(self, nums: List[int]) -> int:
        stack = []
        deletions = 0

        for num in nums:
            if len(stack) % 2 == 0:
                stack.append(num)
            else:
                if stack[-1] == num:
                    deletions += 1
                else:
                    stack.append(num)

        if len(stack) % 2 != 0:
            deletions += 1

        return deletions
```

### 🐍 Python 2: The "WHILE" loop — [`Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach2.py`](./Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach2.py)

```python
class Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach2:
    def minDeletion(self, nums: list[int]) -> int:
        i = 0
        count = 0
        n = len(nums)
        while i < n - 1:
            if nums[i] == nums[i + 1]:
                count += 1
                i += 1
            else:
                i += 2

        if (n - count) % 2 != 0:
            count += 1

        return count
```
