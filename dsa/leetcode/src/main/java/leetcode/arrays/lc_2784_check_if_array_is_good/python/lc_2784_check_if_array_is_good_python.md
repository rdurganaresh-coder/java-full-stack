[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2784 — Check if Array is Good (Python)

## 📖 Problem Statement

You are given an integer array `nums`. We consider an array **good** if it is a permutation of an array `base[n]`.

`base[n] = [1, 2, ..., n - 1, n, n] `(in other words, it is an array of length `n + 1` which contains `1` to `n - 1 `exactly once, plus two occurrences of `n`). For example, `base[1] = [1, 1]` and` base[3] = [1, 2, 3, 3]`.

Return `true` _if the given array is good, otherwise return_ __`false`.

**Note:** A permutation of integers represents an arrangement of these numbers.

**Example 1:**
    
    
    **Input:** nums = [2, 1, 3]
    **Output:** false
    **Explanation:** Since the maximum element of the array is 3, the only candidate n for which this array could be a permutation of base[n], is n = 3. However, base[3] has four elements but array nums has three. Therefore, it can not be a permutation of base[3] = [1, 2, 3, 3]. So the answer is false.
    

**Example 2:**
    
    
    **Input:** nums = [1, 3, 3, 2]
    **Output:** true
    **Explanation:** Since the maximum element of the array is 3, the only candidate n for which this array could be a permutation of base[n], is n = 3. It can be seen that nums is a permutation of base[3] = [1, 2, 3, 3] (by swapping the second and fourth elements in nums, we reach base[3]). Therefore, the answer is true.

**Example 3:**
    
    
    **Input:** nums = [1, 1]
    **Output:** true
    **Explanation:** Since the maximum element of the array is 1, the only candidate n for which this array could be a permutation of base[n], is n = 1. It can be seen that nums is a permutation of base[1] = [1, 1]. Therefore, the answer is true.

**Example 4:**
    
    
    **Input:** nums = [3, 4, 4, 1, 2, 1]
    **Output:** false
    **Explanation:** Since the maximum element of the array is 4, the only candidate n for which this array could be a permutation of base[n], is n = 4. However, base[4] has five elements but array nums has six. Therefore, it can not be a permutation of base[4] = [1, 2, 3, 4, 4]. So the answer is false.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= num[i] <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2784_CheckIfArrayIsGood_Approach1_test.py`](../../../../../../test/python/arrays/lc_2784_check_if_array_is_good/Solution2784_CheckIfArrayIsGood_Approach1_test.py) · [`Solution2784_CheckIfArrayIsGood_Approach2_test.py`](../../../../../../test/python/arrays/lc_2784_check_if_array_is_good/Solution2784_CheckIfArrayIsGood_Approach2_test.py) · [`Solution2784_CheckIfArrayIsGood_Approach3_test.py`](../../../../../../test/python/arrays/lc_2784_check_if_array_is_good/Solution2784_CheckIfArrayIsGood_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2784_CheckIfArrayIsGood_Approach1.py`](./Solution2784_CheckIfArrayIsGood_Approach1.py)

```python
class Solution2784_CheckIfArrayIsGood_Approach1:
    def isGood(self, nums: List[int]) -> bool:
        nums.sort()
        n = len(nums) - 1
        for i in range(n):
            if nums[i] != i + 1:
                return False
        return nums[n] == n
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2784_CheckIfArrayIsGood_Approach2.py`](./Solution2784_CheckIfArrayIsGood_Approach2.py)

```python
class Solution2784_CheckIfArrayIsGood_Approach2:
    def isGood(self, nums: List[int]) -> bool:
        n = len(nums)
        count = [0] * n
        for a in nums:
            if a >= n:
                return False
            if a < n - 1 and count[a] > 0:
                return False
            if a == n - 1 and count[a] > 1:
                return False
            count[a] += 1
        return True
```

### 🐍 Python 3: Python 3   ||   Three versions   ||   T/S: 99%  /  62% — [`Solution2784_CheckIfArrayIsGood_Approach3.py`](./Solution2784_CheckIfArrayIsGood_Approach3.py)

#### 📝 Explanation

**Version 1**

With `sorted` : TC / SC: *O*(*N*log*N*) / *O*(*N*)

---
**Version 2**

With `Counter` :   TC / SC: *O*(*N*) / *O*(*N*)

---
**Version 3**

Counting :   TC / SC: *O*(*N*) / *O*(*N*)
`nums` is a permutation of `base[n]` if and only if their sums, max values, and count of distinct elements are respectively equal. (It's an interesting exercise to show that `sum(base[n]) = (n+3)*n//2`)

[https://leetcode.com/problems/check-if-array-is-good/submissions/2002526643/](https://leetcode.com/problems/check-if-array-is-good/submissions/2002526643/)

_Explanation source: [original post](https://leetcode.com/problems/check-if-array-is-good/solutions/3802569/)_

```python
class Solution2784_CheckIfArrayIsGood_Approach3:
    def isGood(self, nums: List[int]) -> bool:

        n = len(nums)

        return sorted(nums) == list(range(1,n))+[n-1]
```
