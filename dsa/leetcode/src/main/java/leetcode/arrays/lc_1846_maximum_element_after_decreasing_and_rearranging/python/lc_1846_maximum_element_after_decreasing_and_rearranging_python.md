[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1846 — Maximum Element After Decreasing and Rearranging (Python)

## 📖 Problem Statement

You are given an array of positive integers `arr`. Perform some operations (possibly none) on `arr` so that it satisfies these conditions:

  * The value of the **first** element in `arr` must be `1`.
  * The absolute difference between any 2 adjacent elements must be **less than or equal to**`1`. In other words, `abs(arr[i] - arr[i - 1]) <= 1` for each `i` where `1 <= i < arr.length` (**0-indexed**). `abs(x)` is the absolute value of `x`.



There are 2 types of operations that you can perform any number of times:

  * **Decrease** the value of any element of `arr` to a **smaller positive integer**.
  * **Rearrange** the elements of `arr` to be in any order.



Return _the**maximum** possible value of an element in _`arr` _after performing the operations to satisfy the conditions_.

**Example 1:**
    
    
    **Input:** arr = [2,2,1,2,1]
    **Output:** 2
    **Explanation:** 
    We can satisfy the conditions by rearranging arr so it becomes [1,2,2,2,1].
    The largest element in arr is 2.
    

**Example 2:**
    
    
    **Input:** arr = [100,1,1000]
    **Output:** 3
    **Explanation:** 
    One possible way to satisfy the conditions is by doing the following:
    1. Rearrange arr so it becomes [1,100,1000].
    2. Decrease the value of the second element to 2.
    3. Decrease the value of the third element to 3.
    Now arr = [1,2,3], which satisfies the conditions.
    The largest element in arr is 3.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3,4,5]
    **Output:** 5
    **Explanation:** The array already satisfies the conditions, and the largest element is 5.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1_test.py`](../../../../../../test/python/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1_test.py) · [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2_test.py`](../../../../../../test/python/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2_test.py) · [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3_test.py`](../../../../../../test/python/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1.py`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1.py)

```python
class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:
        arr.sort()
        ans = 1
        for i in range(1, len(arr)):
            if arr[i] >= ans + 1:
                ans += 1

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2.py`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2.py)

```python
class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:
        n = len(arr)
        counts = [0] * (n + 1)

        for num in arr:
            counts[min(num, n)] += 1

        ans = 1
        for num in range(2, n + 1):
            ans = min(ans + counts[num], num)

        return ans
```

### 🐍 Python 3: 3ms | Beats 94.63% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3.py`](./Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3.py)

#### 📝 Explanation

---

**Approach**

First, I sort the array in increasing order.

Then I set the first element to `1` because the problem requires it.

Now I go through the remaining elements one by one.

For each element, there are two possibilities:

* If it is already small enough, I keep it.
* If it is too large, I decrease it to `previous + 1`.

So the new value becomes:

`arr[i] = min(arr[i], arr[i - 1] + 1)`

This guarantees two things:

* The array always satisfies the adjacent difference condition.
* Every element is as large as possible, so the last element becomes the maximum possible answer.

Finally, I return the last element of the array.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/solutions/8362298/)_

```python
class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach3:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:

        arr.sort()

        arr[0] = 1

        for i in range(1, len(arr)):
            arr[i] = min(arr[i], arr[i - 1] + 1)

        return arr[-1]
```
