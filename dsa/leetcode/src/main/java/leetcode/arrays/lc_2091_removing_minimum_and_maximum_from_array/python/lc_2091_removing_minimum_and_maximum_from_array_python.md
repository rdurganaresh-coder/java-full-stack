[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2091 — Removing Minimum and Maximum From Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of **distinct** integers `nums`.

There is an element in `nums` that has the **lowest** value and an element that has the **highest** value. We call them the **minimum** and **maximum** respectively. Your goal is to remove **both** these elements from the array.

A **deletion** is defined as either removing an element from the **front** of the array or removing an element from the **back** of the array.

Return the **minimum** number of deletions it would take to remove **both** the **minimum** and **maximum** element from the array.

**Example 1:**
    
    
    **Input:** nums = [2,_**10**_ ,7,5,4,_**1**_ ,8,6]
    **Output:** 5
    **Explanation:** 
    The minimum element in the array is nums[5], which is 1.
    The maximum element in the array is nums[1], which is 10.
    We can remove both the minimum and maximum by removing 2 elements from the front and 3 elements from the back.
    This results in 2 + 3 = 5 deletions, which is the minimum number possible.
    

**Example 2:**
    
    
    **Input:** nums = [0,_**-4**_ ,_**19**_ ,1,8,-2,-3,5]
    **Output:** 3
    **Explanation:** 
    The minimum element in the array is nums[1], which is -4.
    The maximum element in the array is nums[2], which is 19.
    We can remove both the minimum and maximum by removing 3 elements from the front.
    This results in only 3 deletions, which is the minimum number possible.
    

**Example 3:**
    
    
    **Input:** nums = [_**101**_]
    **Output:** 1
    **Explanation:**  
    There is only one element in the array, which makes it both the minimum and maximum element.
    We can remove it with 1 deletion.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`
  * The integers in `nums` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2091_RemovingMinimumAndMaximumFromArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2091_removing_minimum_and_maximum_from_array/Solution2091_RemovingMinimumAndMaximumFromArray_Approach1_test.py) · [`Solution2091_RemovingMinimumAndMaximumFromArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2091_removing_minimum_and_maximum_from_array/Solution2091_RemovingMinimumAndMaximumFromArray_Approach2_test.py) · [`Solution2091_RemovingMinimumAndMaximumFromArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2091_removing_minimum_and_maximum_from_array/Solution2091_RemovingMinimumAndMaximumFromArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2091_RemovingMinimumAndMaximumFromArray_Approach1.py`](./Solution2091_RemovingMinimumAndMaximumFromArray_Approach1.py)

```python
class Solution2091_RemovingMinimumAndMaximumFromArray_Approach1:
    def minimumDeletions(self, nums: List[int]) -> int:
        minidx = nums.index(min(nums))
        maxidx = nums.index(max(nums))
        l = min(minidx, maxidx)  # The smaller value in the most valuable index
        r = max(minidx, maxidx)  # The bigger value in the most valuable index
        n = len(nums)
        return min(
            r + 1, n - l, l + 1 + n - r
        )  # Calculate the minimum number of deletions in three cases
```

### 🐍 Python 2: Easy solution | Just think of 3 ways to delete | Java/C++/Python/Go — [`Solution2091_RemovingMinimumAndMaximumFromArray_Approach2.py`](./Solution2091_RemovingMinimumAndMaximumFromArray_Approach2.py)

#### 📝 Explanation

**Intuition**

We only need the **indices** of the minimum and maximum elements; their actual values no longer matter once we know their positions.

Let their indices be `right` and `left`, with `right < left`. Since we can only remove elements from the front or back, the main question is how many elements we should remove from each side.

Suppose we remove `i` elements from the front. Depending on where `i` stops, either both target elements have been removed, or one of them still needs to be removed from the back. By checking every possible `i`, we can find the minimum total number of deletions.

**Approach**

First, scan the array to find the indices of the minimum and maximum elements. We then reorder them so that `right < left`.

Next, try every possible number `i` of deletions from the front.

There are three cases:

* If `i <= right`, the element at `right` is still present, so we remove it from the back. The total is `i + n - right`.
* If `right < i <= left`, the element at `right` has already been removed, but the element at `left` is still present. We remove it from the back, giving `i + n - left`.
* If `i > left`, both elements have already been removed from the front, so the total is simply `i`.

For every possible `i`, we calculate the required deletions and keep the minimum.

**Algorithm**

1. Find the indices of the minimum and maximum elements.
2. Reorder them so that `right < left`.
3. Initialize the answer `ans` to `n`.
4. For every `i` from `0` to `n`:
   * Determine whether the element at `right` or `left` is still present after removing `i` elements from the front.
   * Calculate the additional deletions needed from the back.
   * Update `ans` with the minimum total.
5. Return `ans`.

**Complexity**

**Time Complexity:** `O(n)` — One pass finds the minimum and maximum indices, and another checks all possible front deletions.

**Space Complexity:** `O(1)` — Only a few variables are used.

_Explanation source: [original post](https://leetcode.com/problems/removing-minimum-and-maximum-from-array/solutions/8490090/)_

```python
class Solution2091_RemovingMinimumAndMaximumFromArray_Approach2:
    def minimumDeletions(self, nums: List[int]) -> int:
        n = len(nums)
        left = 0
        right = 0

        for i in range(1, n):
            if nums[i] < nums[left]:
                left = i

            if nums[i] > nums[right]:
                right = i

        if left < right:
            left, right = right, left

        ans = n

        for i in range(n + 1):
            extra = 0

            if right >= i:
                extra = n - right
            elif left >= i:
                extra = n - left

            ans = min(ans, i + extra)

        return ans
```

### 🐍 Python 3: ᯓ★ 100% beats | Only 3 Ways! | Simple Approach with Visualization ✈︎ — [`Solution2091_RemovingMinimumAndMaximumFromArray_Approach3.py`](./Solution2091_RemovingMinimumAndMaximumFromArray_Approach3.py)

#### 📝 Explanation

**ᯓ★ Intuition**

Since we can only delete from the front or the back, removing an element at index `i` costs either `i+1` deletions (from front) or `n-i` deletions (from back).

So really, we just need to find the indices of the min and max elements, and decide the cheapest way to clear both using the **smaller** and **larger** of the two indices, call them `left` and `right`.

There are only 3 possible strategies:

The answer is simply the **minimum of these three**.

**ᯓ★ Approach**

**Example 1:**

**There are only three meaningful ways to remove both positions.**

**Take the Minimum**

 ---

**ᯓ★ Code**

**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

We only use a few integer variables.

---

**ᯓ★ Upvote!**

_Explanation source: [original post](https://leetcode.com/problems/removing-minimum-and-maximum-from-array/solutions/8490080/)_

```python
class Solution2091_RemovingMinimumAndMaximumFromArray_Approach3:
    def minimumDeletions(self, nums):
        n = len(nums)

        minIndex = nums.index(min(nums))
        maxIndex = nums.index(max(nums))

        left = min(minIndex, maxIndex)
        right = max(minIndex, maxIndex)

        # Remove both from the front
        front = right + 1

        # Remove both from the back
        back = n - left

        # Remove one from each side
        frontBack = (left + 1) + (n - right)

        return min(front, back, frontBack)
```
