[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2567 — Minimum Score by Changing Two Elements (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

  * The **low** score of `nums` is the **minimum** absolute difference between elements at two different indices in `nums`.
  * The **high** score of `nums` is the **maximum** absolute difference between elements at two different indices in `nums`.
  * The **score** of `nums` is the sum of the **high** and **low** scores.



Return the **minimum score** after **changing two elements** of `nums`.

**Example 1:**

**Input:** nums = [1,4,7,8,5]

**Output:** 3

**Explanation:**

  * Change `nums[0]` and `nums[1]` to be 6 so that `nums` becomes [6,6,7,8,5].
  * The low score is the minimum absolute difference: |6 - 6| = 0.
  * The high score is the maximum absolute difference: |8 - 5| = 3.
  * The sum of high and low score is 3.



**Example 2:**

**Input:** nums = [1,4,3]

**Output:** 0

**Explanation:**

  * Change `nums[1]` and `nums[2]` to 1 so that `nums` becomes [1,1,1].
  * The sum of maximum absolute difference and minimum absolute difference is 0.



**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2567_MinimumScoreByChangingTwoElements_Approach1_test.py`](../../../../../../test/python/arrays/lc_2567_minimum_score_by_changing_two_elements/Solution2567_MinimumScoreByChangingTwoElements_Approach1_test.py) · [`Solution2567_MinimumScoreByChangingTwoElements_Approach2_test.py`](../../../../../../test/python/arrays/lc_2567_minimum_score_by_changing_two_elements/Solution2567_MinimumScoreByChangingTwoElements_Approach2_test.py) · [`Solution2567_MinimumScoreByChangingTwoElements_Approach3_test.py`](../../../../../../test/python/arrays/lc_2567_minimum_score_by_changing_two_elements/Solution2567_MinimumScoreByChangingTwoElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2567_MinimumScoreByChangingTwoElements_Approach1.py`](./Solution2567_MinimumScoreByChangingTwoElements_Approach1.py)

```python
class Solution2567_MinimumScoreByChangingTwoElements_Approach1:
    def minimizeSum(self, nums: List[int]) -> int:
        n = len(nums)
        nums.sort()
        return min(
            nums[n - 1] - nums[2], nums[n - 2] - nums[1], nums[n - 3] - nums[0]
        )
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2567_MinimumScoreByChangingTwoElements_Approach2.py`](./Solution2567_MinimumScoreByChangingTwoElements_Approach2.py)

```python
class Solution2567_MinimumScoreByChangingTwoElements_Approach2:
    def minimizeSum(self, nums: List[int]) -> int:
        mn1 = mn2 = mn3 = inf
        mx1 = mx2 = mx3 = -inf

        for x in nums:
            if x < mn1:
                mn1, mn2, mn3 = x, mn1, mn2
            elif x < mn2:
                mn2, mn3 = x, mn2
            elif x < mn3:
                mn3 = x

            if x > mx1:
                mx1, mx2, mx3 = x, mx1, mx2
            elif x > mx2:
                mx2, mx3 = x, mx2
            elif x > mx3:
                mx3 = x

        return min(mx1 - mn3, mx2 - mn2, mx3 - mn1)
```

### 🐍 Python 3: ✅ Trim the Ends: Left, Right or Both | O(n) | Beats 100% — [`Solution2567_MinimumScoreByChangingTwoElements_Approach3.py`](./Solution2567_MinimumScoreByChangingTwoElements_Approach3.py)

#### 📝 Explanation

**Intuition**

**Two scores.**
The low score is the smallest difference between two numbers. The high score is the largest one, which is always . Example 1:

For the initial array  and , so .

**Shrink the high score.**
Changing a middle number moves neither  nor , so both changes go to the ends. That leaves three options: the 2 smallest, 1 of each, or the 2 largest:

**The low score is 0 by construction.**
Give each changed number the value of a number we keep. That makes a duplicate, so the low score is , and the changed numbers stay inside the range:

**Pair the ends.**
Each option is one of the 3 largest values minus one of the 3 smallest:

The question is how to find them. We can always sort the array:

But there is a better way.

**Approach | O(n)**

**Only 6 numbers matter.**
The answer needs just the 3 smallest and the 3 largest values, so there's no need to sort. One pass finds them in $$O(n)$$.

**Python and C++ have it built in.**
Python's  and  keep a heap of 3 values as they scan, and C++'s  into a 3-element array does the same:

**Elsewhere, keep 3 by hand.**
Keep the 3 smallest values so far in a sorted array. A new value below the last one pushes it out and slides into place:

**The largest are the smallest negatives.**
The 3 smallest values of  are minus the 3 largest of , so one helper handles both ends:

**Complexity**

**Time** $$O(n)$$: one pass for the 3 smallest and one for the 3 largest.
**Space** $$O(1)$$: two arrays of 3.

**Bonus: One Line | Beats 100%**

Reverse the 3 smallest and subtract them from the 3 largest, position by position:

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-by-changing-two-elements/solutions/8617338/)_

```python
class Solution2567_MinimumScoreByChangingTwoElements_Approach3:
    def minimizeSum(self, nums: List[int]) -> int:
        small = nsmallest(3, nums)
        large = nlargest(3, nums)
        return min(large[0] - small[2], large[1] - small[1], large[2] - small[0])
```
