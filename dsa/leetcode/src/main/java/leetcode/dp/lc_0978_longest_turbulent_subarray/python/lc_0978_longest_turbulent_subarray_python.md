[← Back to Dynamic Programming](../../README.md)

# 🧩 #978 — Longest Turbulent Subarray (Python)

## 📖 Problem Statement

Given an integer array `arr`, return _the length of a maximum size turbulent subarray of_ `arr`.

A subarray is **turbulent** if the comparison sign flips between each adjacent pair of elements in the subarray.

More formally, a subarray `[arr[i], arr[i + 1], ..., arr[j]]` of `arr` is said to be turbulent if and only if:

  * For `i <= k < j`: 
    * `arr[k] > arr[k + 1]` when `k` is odd, and
    * `arr[k] < arr[k + 1]` when `k` is even.
  * Or, for `i <= k < j`: 
    * `arr[k] > arr[k + 1]` when `k` is even, and
    * `arr[k] < arr[k + 1]` when `k` is odd.



**Example 1:**
    
    
    **Input:** arr = [9,4,2,10,7,8,8,1,9]
    **Output:** 5
    **Explanation:** arr[1] > arr[2] < arr[3] > arr[4] < arr[5]
    

**Example 2:**
    
    
    **Input:** arr = [4,8,12,16]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** arr = [100]
    **Output:** 1
    

**Constraints:**

  * `1 <= arr.length <= 4 * 10^4`
  * `0 <= arr[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0978_LongestTurbulentSubarray_Approach1_test.py`](../../../../../../test/python/dp/lc_0978_longest_turbulent_subarray/Solution0978_LongestTurbulentSubarray_Approach1_test.py) · [`Solution0978_LongestTurbulentSubarray_Approach2_test.py`](../../../../../../test/python/dp/lc_0978_longest_turbulent_subarray/Solution0978_LongestTurbulentSubarray_Approach2_test.py) · [`Solution0978_LongestTurbulentSubarray_Approach3_test.py`](../../../../../../test/python/dp/lc_0978_longest_turbulent_subarray/Solution0978_LongestTurbulentSubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0978_LongestTurbulentSubarray_Approach1.py`](./Solution0978_LongestTurbulentSubarray_Approach1.py)

```python
class Solution0978_LongestTurbulentSubarray_Approach1:
    def maxTurbulenceSize(self, A):
        N = len(A)
        if N < 2:
            return N

        ans = 1
        anchor = 0

        def compare(x, y):
            if x < y:
                return -1
            if x > y:
                return 1
            return 0

        for i in range(1, N):
            c = compare(A[i - 1], A[i])
            if c == 0:
                anchor = i
            else:
                if i == N - 1 or c * compare(A[i], A[i + 1]) != -1:
                    ans = max(ans, i - anchor + 1)
                    anchor = i
        return ans
```

### 🐍 Python 2: Python3 | Sliding Window | Linear time🔥 — [`Solution0978_LongestTurbulentSubarray_Approach2.py`](./Solution0978_LongestTurbulentSubarray_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We use sliding window to solve this problem.
The different part about this solution and the traditional sliding window is that, instead of shrinking the window by one. We simply remove the window, and restart a window at right. Our edge case to be considered here is when `arr[right-1] == arr[right]`, in these cases, we compare original `res` with `1`.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/longest-turbulent-subarray/solutions/7203855/)_

```python
class Solution0978_LongestTurbulentSubarray_Approach2:
    def maxTurbulenceSize(self, arr: List[int]) -> int:
        left = 0
        res = 1
        n = len(arr)
        for right in range(1, n):
            if arr[right-1] == arr[right]:
                res = max(res, 1)
                left = right
            elif right+1 < n and not (arr[right-1] < arr[right] > arr[right+1]) and not (arr[right-1] > arr[right] < arr[right+1]):
                res = max(right - left + 1, res)
                left = right
            else:
                res = max(right-left+1, res)
        return res
```

### 🐍 Python 3: NeetCode Python — [`Solution0978_LongestTurbulentSubarray_Approach3.py`](./Solution0978_LongestTurbulentSubarray_Approach3.py)

```python
class Solution0978_LongestTurbulentSubarray_Approach3:
    def maxTurbulenceSize(self, arr: List[int]) -> int:
        l, r = 0, 1
        res, prev = 1, ""

        while r < len(arr):
            if arr[r - 1] > arr[r] and prev != ">":
                res = max(res, r - l + 1)
                r += 1
                prev = ">"
            elif arr[r - 1] < arr[r] and prev != "<":
                res = max(res, r - l + 1)
                r += 1
                prev = "<"
            else:
                r = r + 1 if arr[r] == arr[r - 1] else r
                l = r - 1
                prev = ""
        return res
```
