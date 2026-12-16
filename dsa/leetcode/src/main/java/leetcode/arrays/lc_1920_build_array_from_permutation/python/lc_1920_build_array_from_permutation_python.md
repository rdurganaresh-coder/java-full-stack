[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1920 — Build Array from Permutation (Python)

## 📖 Problem Statement

Given a **zero-based permutation** `nums` (**0-indexed**), build an array `ans` of the **same length** where `ans[i] = nums[nums[i]]` for each `0 <= i < nums.length` and return it.

A **zero-based permutation** `nums` is an array of **distinct** integers from `0` to `nums.length - 1` (**inclusive**).

**Example 1:**
    
    
    **Input:** nums = [0,2,1,5,3,4]
    **Output:** [0,1,2,4,5,3]**Explanation:** The array ans is built as follows: 
    ans = [nums[nums[0]], nums[nums[1]], nums[nums[2]], nums[nums[3]], nums[nums[4]], nums[nums[5]]]
        = [nums[0], nums[2], nums[1], nums[5], nums[3], nums[4]]
        = [0,1,2,4,5,3]

**Example 2:**
    
    
    **Input:** nums = [5,0,1,2,3,4]
    **Output:** [4,5,0,1,2,3]
    **Explanation:** The array ans is built as follows:
    ans = [nums[nums[0]], nums[nums[1]], nums[nums[2]], nums[nums[3]], nums[nums[4]], nums[nums[5]]]
        = [nums[5], nums[0], nums[1], nums[2], nums[3], nums[4]]
        = [4,5,0,1,2,3]

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] < nums.length`
  * The elements in `nums` are **distinct**.



**Follow-up:** Can you solve it without using an extra space (i.e., `O(1)` memory)?

---

## 🐍 Python Solutions

**Python tests:** [`Solution1920_BuildArrayFromPermutation_Approach1_test.py`](../../../../../../test/python/arrays/lc_1920_build_array_from_permutation/Solution1920_BuildArrayFromPermutation_Approach1_test.py) · [`Solution1920_BuildArrayFromPermutation_Approach2_test.py`](../../../../../../test/python/arrays/lc_1920_build_array_from_permutation/Solution1920_BuildArrayFromPermutation_Approach2_test.py) · [`Solution1920_BuildArrayFromPermutation_Approach3_test.py`](../../../../../../test/python/arrays/lc_1920_build_array_from_permutation/Solution1920_BuildArrayFromPermutation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1920_BuildArrayFromPermutation_Approach1.py`](./Solution1920_BuildArrayFromPermutation_Approach1.py)

```python
class Solution1920_BuildArrayFromPermutation_Approach1:
    def buildArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        return [nums[nums[_]] for _ in range(n)]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1920_BuildArrayFromPermutation_Approach2.py`](./Solution1920_BuildArrayFromPermutation_Approach2.py)

```python
class Solution1920_BuildArrayFromPermutation_Approach2:
    def buildArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        # Build the final value on the first iteration
        for i in range(n):
            nums[i] += 1000 * (nums[nums[i]] % 1000)
        # Modified to final value on the second iteration
        for i in range(n):
            nums[i] //= 1000
        return nums
```

### 🐍 Python 3: 1 pass/1-liner vs space O(1)||beats 100% — [`Solution1920_BuildArrayFromPermutation_Approach3.py`](./Solution1920_BuildArrayFromPermutation_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very easy. There are no more questions on dominoes
Provide 2 kinds of solutions.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. 1st solution is 1-pass; Python is 1-liner
2. 2nd solution uses bit manipulation for the 1st pass by adding the number with bitwise shifting; then in 2nd loop use bitwise shift for each item.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$ if counting `ans`
2nd C++ : $O(1)$
**Code|1-pass C++ Python 0ms**

**Space O(1) |0ms**

_Explanation source: [original post](https://leetcode.com/problems/build-array-from-permutation/solutions/6718340/)_

```python
class Solution1920_BuildArrayFromPermutation_Approach3:
    def buildArray(self, nums: List[int]) -> List[int]:
        return [nums[x] for x in nums]
```
