[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #941 — Valid Mountain Array (Python)

## 📖 Problem Statement

Given an array of integers `arr`, return _`true` if and only if it is a valid mountain array_.

Recall that arr is a mountain array if and only if:

  * `arr.length >= 3`
  * There exists some `i` with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i] `
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`

![](../java/images/lc_0941_valid_mountain_array_img1.png)

**Example 1:**
    
    
    **Input:** arr = [2,1]
    **Output:** false
    

**Example 2:**
    
    
    **Input:** arr = [3,5,5]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [0,3,2,1]
    **Output:** true
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `0 <= arr[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0941_ValidMountainArray_test.py`](../../../../../../test/python/arrays/lc_0941_valid_mountain_array/Solution0941_ValidMountainArray_test.py)

### 🐍 Python 1: Runtime Beats 99.85%. Memory Beats 97.42%✅ — [`Solution0941_ValidMountainArray.py`](./Solution0941_ValidMountainArray.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/valid-mountain-array/solutions/7857754/)_

```python
class Solution0941_ValidMountainArray:
    def validMountainArray(self, arr: List[int]) -> bool:
        n = len(arr)
        i = 0

        # 1. Climb up
        while i+1 < n and arr[i] < arr[i+1]:
            i += 1

        # 2. Peak check: Peak can't be first or last element
        if i == 0 or i == n-1:
            return False

        # 3. Climb down
        while i+1 < n and arr[i] > arr[i+1]:
            i += 1

        # 4. If we reached the end, it's a mountain
        return i == n-1
```
