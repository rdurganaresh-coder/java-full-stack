[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3069 — Distribute Elements Into Two Arrays I (Python)

## 📖 Problem Statement

You are given a **1-indexed** array of **distinct** integers `nums` of length `n`.

You need to distribute all the elements of `nums` between two arrays `arr1` and `arr2` using `n` operations. In the first operation, append `nums[1]` to `arr1`. In the second operation, append `nums[2]` to `arr2`. Afterwards, in the `i^th` operation:

  * If the last element of `arr1` is**greater** than the last element of `arr2`, append `nums[i]` to `arr1`. Otherwise, append `nums[i]` to `arr2`.



The array `result` is formed by concatenating the arrays `arr1` and `arr2`. Concatenating two arrays appends the second to the end of the first; for example, concatenating `[1,2,3]` with `[4,5,6]` gives `[1,2,3,4,5,6]`.

Return _the array_ `result`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3]
    **Output:** [2,3,1]
    **Explanation:** After the first 2 operations, arr1 = [2] and arr2 = [1].
    In the 3^rd operation, as the last element of arr1 is greater than the last element of arr2 (2 > 1), append nums[3] to arr1.
    After 3 operations, arr1 = [2,3] and arr2 = [1].
    Hence, the array result formed by concatenation is [2,3,1].
    

**Example 2:**
    
    
    **Input:** nums = [5,4,3,8]
    **Output:** [5,3,4,8]
    **Explanation:** After the first 2 operations, arr1 = [5] and arr2 = [4].
    In the 3^rd operation, as the last element of arr1 is greater than the last element of arr2 (5 > 4), append nums[3] to arr1, hence arr1 becomes [5,3].
    In the 4^th operation, as the last element of arr2 is greater than the last element of arr1 (4 > 3), append nums[4] to arr2, hence arr2 becomes [4,8].
    After 4 operations, arr1 = [5,3] and arr2 = [4,8].
    Hence, the array result formed by concatenation is [5,3,4,8].
    

**Constraints:**

  * `3 <= n <= 50`
  * `1 <= nums[i] <= 100`
  * All elements in `nums` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3069_DistributeElementsIntoTwoArraysI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/Solution3069_DistributeElementsIntoTwoArraysI_Approach1_test.py) · [`Solution3069_DistributeElementsIntoTwoArraysI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/Solution3069_DistributeElementsIntoTwoArraysI_Approach2_test.py) · [`Solution3069_DistributeElementsIntoTwoArraysI_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/Solution3069_DistributeElementsIntoTwoArraysI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3069_DistributeElementsIntoTwoArraysI_Approach1.py`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach1.py)

```python
class Solution3069_DistributeElementsIntoTwoArraysI_Approach1:
    def resultArray(self, nums: List[int]) -> List[int]:
        arr1 = [nums[0]]
        arr2 = [nums[1]]
        for i in range(2, len(nums)):
            if arr1[-1] > arr2[-1]:
                arr1.append(nums[i])
            else:
                arr2.append(nums[i])
        return arr1 + arr2
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3069_DistributeElementsIntoTwoArraysI_Approach2.py`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach2.py)

```python
class Solution3069_DistributeElementsIntoTwoArraysI_Approach2:
    def resultArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        arr = [0] * n
        arr[0] = nums[0]
        arr[n - 1] = nums[1]
        idx, revIdx = 0, n - 1
        for i in range(2, n):
            if arr[idx] > arr[revIdx]:
                idx += 1
                arr[idx] = nums[i]
            else:
                revIdx -= 1
                arr[revIdx] = nums[i]
        l, r = revIdx, n - 1
        while l < r:
            arr[l], arr[r] = arr[r], arr[l]
            l += 1
            r -= 1
        return arr
```

### 🐍 Python 3: Branchless loop |beats 100% — [`Solution3069_DistributeElementsIntoTwoArraysI_Approach3.py`](./Solution3069_DistributeElementsIntoTwoArraysI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[This video explains how to implement branchless codes in Python & C++.]
Simultate what the question says.
Use `vector<int> A[2]={{nums[0]}, {nums[1]}}` to drop the if-branches in the loop.

Implementations: C++ & Python, C
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `vector<int> A[2]={{nums[0]}, {nums[1]}}`
2. let `n=|nums|`
3. Proceed the loop for i in `[2, n-1]`: `A[A[0].back()<=A[1].back()].push_back(nums[i])`
4. Apply `A[0].insert(A[0].end(), A[1].begin(), A[1].end());` which is `O(|A[1]|)`
5. `A[0]` is the answer.
6. Add a Python implementation which is also 0ms code
7. Add a C code. Reuse `nums` for `A[0]`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+|A[1]|)=O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code C++0ms**

**Python |0ms**

**C code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/distribute-elements-into-two-arrays-i/solutions/8471181/)_

```python
class Solution3069_DistributeElementsIntoTwoArraysI_Approach3:
    def resultArray(self, nums: List[int]) -> List[int]:
        A=([nums[0]], [nums[1]])
        for x in nums[2:]:
            A[A[0][-1]<=A[1][-1]].append(x)
        return A[0]+A[1]
```
