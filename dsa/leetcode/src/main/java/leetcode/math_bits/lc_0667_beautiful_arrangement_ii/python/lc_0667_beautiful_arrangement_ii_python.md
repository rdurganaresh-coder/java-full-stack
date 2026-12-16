[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #667 — Beautiful Arrangement II (Python)

## 📖 Problem Statement

Given two integers `n` and `k`, construct a list `answer` that contains `n` different positive integers ranging from `1` to `n` and obeys the following requirement:

  * Suppose this list is `answer = [a_1, a_2, a_3, ... , a_n]`, then the list `[|a_1 - a_2|, |a_2 - a_3|, |a_3 - a_4|, ... , |a_n-1 - a_n|]` has exactly `k` distinct integers.



Return _the list_ `answer`. If there multiple valid answers, return **any of them**.

**Example 1:**
    
    
    **Input:** n = 3, k = 1
    **Output:** [1,2,3]
    Explanation: The [1,2,3] has three different positive integers ranging from 1 to 3, and the [1,1] has exactly 1 distinct integer: 1
    

**Example 2:**
    
    
    **Input:** n = 3, k = 2
    **Output:** [1,3,2]
    Explanation: The [1,3,2] has three different positive integers ranging from 1 to 3, and the [2,1] has exactly 2 distinct integers: 1 and 2.
    

**Constraints:**

  * `1 <= k < n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0667_BeautifulArrangementIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0667_beautiful_arrangement_ii/Solution0667_BeautifulArrangementIi_Approach1_test.py) · [`Solution0667_BeautifulArrangementIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0667_beautiful_arrangement_ii/Solution0667_BeautifulArrangementIi_Approach2_test.py) · [`Solution0667_BeautifulArrangementIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0667_beautiful_arrangement_ii/Solution0667_BeautifulArrangementIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0667_BeautifulArrangementIi_Approach1.py`](./Solution0667_BeautifulArrangementIi_Approach1.py)

```python
class Solution0667_BeautifulArrangementIi_Approach1:
    def permutations(self, nums):
        ans = []
        self.permute(ans, nums, 0)
        return ans

    def permute(self, ans, nums, start):
        if start >= len(nums):
            ans.append(nums[:])
        else:
            for i in range(start, len(nums)):
                nums[start], nums[i] = nums[i], nums[start]
                self.permute(ans, nums, start + 1)
                nums[start], nums[i] = nums[i], nums[start]

    def numUniqueDiffs(self, arr):
        seen = [False] * len(arr)
        ans = 0
        for i in range(len(arr) - 1):
            delta = abs(arr[i] - arr[i + 1])
            if not seen[delta]:
                ans += 1
                seen[delta] = True
        return ans

    def constructArray(self, n, k):
        nums = [i + 1 for i in range(n)]
        for cand in self.permutations(nums):
            if self.numUniqueDiffs(cand) == k:
                return cand
        return []
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0667_BeautifulArrangementIi_Approach2.py`](./Solution0667_BeautifulArrangementIi_Approach2.py)

```python
class Solution0667_BeautifulArrangementIi_Approach2:
    def constructArray(self, n: int, k: int) -> List[int]:
        ans = [0] * n
        c = 0
        for v in range(1, n - k):
            ans[c] = v
            c += 1
        for i in range(k + 1):
            ans[c] = n - k + i // 2 if i % 2 == 0 else n - i // 2
            c += 1
        return ans
```

### 🐍 Python 3: Fastest and simplest algorithm — [`Solution0667_BeautifulArrangementIi_Approach3.py`](./Solution0667_BeautifulArrangementIi_Approach3.py)

#### 📝 Explanation

**Problem definition**

For the output array, you need to calculate the absolute difference of each adjacent items. The number of unique absolute differences needs to be exactly k.
For example in [1,3,2]:
abs(1-3) = 2
abs(3-2) = 1
Thus [2,1] with 2 unique values as in example 2.
credits: [@Frans Valli](/u/FransV)

**Approach**

Divide the array into 2 halves. The left half will contain numbers continously increasing by 1. The right half will contain numbers, such that the **differences** are continously decreasing by 1.

Move the max element to (n-k) index. The left half will have `1, 2, 3, ... n-k+1`. The right half will contain minimum and maximum numbers (from the elements that are left over)

Example:
For n=6 and k=1: Base case: max is at 6th position:
1,2,3,4,5,6
differences:
 1,1,1,1,1

For n=6 and k=2: Max is at 5th position
1,2,3,4,6,5
differences:
 1,1,1,2,1 -> 2 unique

For n=6 and k=3: Max is at 4th position
1,2,3,6,4,5
differences:
 1,1,3,2,1 -> 3 unique

For n=6 and k=4: Max is at 3rd position
1,2,6,3,5,4
differences:
 1,4,3,2,1   -> 4 unique

For n=6 and k=5: Max is at 2nd position
1,6,2,5,3,4
differences:
 5,4,3,2,1 -> 5 unique

**Procedure**

Let's take example of n=6 and k=3:
Let max = 6 and min =1

First add all n-k elements to result while incrementing min
res = [1,2,3], min = 4,max=6

Then, add max and min to the result alternatively, decreasing max and increasing min when adding them

Steps:
res = [1,2,3,6], min = 4, max = 5

res = [1,2,3,6,4], min = 5, max = 5

res = [1,2,3,6,4,5], min = 5, max = 4

credits: [@piyushkumar1993](/u/piyushkumar1993)

_Explanation source: [original post](https://leetcode.com/problems/beautiful-arrangement-ii/solutions/6925010/)_

```python
class Solution0667_BeautifulArrangementIi_Approach3:
    def constructArray(self, n: int, k: int) -> List[int]:
        res = []
        left, right = 1, n

        # 1,2,3... 
        for i in range(n-k):
            res.append(left)
            left += 1

        # maximum element at (n-k)th index
        res.append(right)
        right -= 1

        # for index b/w [n-k+1,n) -> alternate b/w min and max
        add_left = True
        for i in range(n-k+1, n):
            if add_left:
                res.append(left)
                left += 1
            else:
                res.append(right)
                right -= 1

            add_left = not add_left

        return res
```
