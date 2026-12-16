[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2951 — Find the Peaks (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `mountain`. Your task is to find all the **peaks** in the `mountain` array.

Return _an array that consists of_ indices _of**peaks** in the given array in **any order**._

**Notes:**

  * A **peak** is defined as an element that is **strictly greater** than its neighboring elements.
  * The first and last elements of the array are **not** a peak.



**Example 1:**
    
    
    **Input:** mountain = [2,4,4]
    **Output:** []
    **Explanation:** mountain[0] and mountain[2] can not be a peak because they are first and last elements of the array.
    mountain[1] also can not be a peak because it is not strictly greater than mountain[2].
    So the answer is [].
    

**Example 2:**
    
    
    **Input:** mountain = [1,4,3,8,5]
    **Output:** [1,3]
    **Explanation:** mountain[0] and mountain[4] can not be a peak because they are first and last elements of the array.
    mountain[2] also can not be a peak because it is not strictly greater than mountain[3] and mountain[1].
    But mountain [1] and mountain[3] are strictly greater than their neighboring elements.
    So the answer is [1,3].
    

**Constraints:**

  * `3 <= mountain.length <= 100`
  * `1 <= mountain[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2951_FindThePeaks_Approach1_test.py`](../../../../../../test/python/arrays/lc_2951_find_the_peaks/Solution2951_FindThePeaks_Approach1_test.py) · [`Solution2951_FindThePeaks_Approach2_test.py`](../../../../../../test/python/arrays/lc_2951_find_the_peaks/Solution2951_FindThePeaks_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   sliding window   ||   T/S: 99% / 57% — [`Solution2951_FindThePeaks_Approach1.py`](./Solution2951_FindThePeaks_Approach1.py)

#### 📝 Explanation

Something a little different...

[https://leetcode.com/problems/find-the-peaks/submissions/2213558246/](https://leetcode.com/problems/find-the-peaks/submissions/2213558246/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*M*), in which *N* ~ `len(mountain)` and *M* ~ the count of peaks.

_Explanation source: [original post](https://leetcode.com/problems/find-the-peaks/solutions/4358663/)_

```python
class Solution2951_FindThePeaks_Approach1:
    def findPeaks(self, mountain: List[int]) -> List[int]:

        res = []
        lft, mid = mountain[:2]

        for i in range(2, len(mountain)):
            if lft < mid > mountain[i]:
                res.append(i - 1)

            lft, mid = mid, mountain[i]

        return res
```

### 🐍 Python 2: Aaju Baju Dekh Raju | Simple O(n) Neighbor Check [15 Languages] — [`Solution2951_FindThePeaks_Approach2.py`](./Solution2951_FindThePeaks_Approach2.py)

#### 📝 Explanation

**Intuition**

A peak in an array is strictly greater than both its immediate left and right neighbors. Because the first and last elements lack two neighbors, they can never be peaks. Scanning only the interior elements from index `1` to `n - 2` and checking both neighbors directly finds all valid peak indices.

**Approach**

1. Initialize an empty dynamic array/list to store the indices of the peaks.
2. Iterate through the array starting from index `1` up to `length - 2`.
3. For each index `i`, check if `mountain[i] > mountain[i - 1]` and `mountain[i] > mountain[i + 1]`.
4. If both conditions hold, append `i` to the result list.
5. Return the result list after the loop finishes.

**Complexity**

- Time complexity:
$$O(n)$$
— We perform a single linear pass through the array of size $n$, doing constant-time comparisons at each step.

- Space complexity:
$$O(1)$$
— Excluding the output list required to return the answer, only a few scalar variables are used. (If counting the output list, worst-case space is $$O(n)$$).

_Explanation source: [original post](https://leetcode.com/problems/find-the-peaks/solutions/8627828/)_

```python
class Solution2951_FindThePeaks_Approach2:
    def findPeaks(self, mountain: List[int]) -> List[int]:
        res = []
        for i in range(1, len(mountain) - 1):
            if mountain[i] > mountain[i + 1] and mountain[i] > mountain[i - 1]:
                res.append(i)
        return res
```
