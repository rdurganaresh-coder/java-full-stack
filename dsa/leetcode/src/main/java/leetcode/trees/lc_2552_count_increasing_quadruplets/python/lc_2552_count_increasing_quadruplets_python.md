[← Back to Trees & Tries](../../README.md)

# 🧩 #2552 — Count Increasing Quadruplets (Python)

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of size `n` containing all numbers from `1` to `n`, return _the number of increasing quadruplets_.

A quadruplet `(i, j, k, l)` is increasing if:

  * `0 <= i < j < k < l < n`, and
  * `nums[i] < nums[k] < nums[j] < nums[l]`.



**Example 1:**
    
    
    **Input:** nums = [1,3,2,4,5]
    **Output:** 2
    **Explanation:** 
    - When i = 0, j = 1, k = 2, and l = 3, nums[i] < nums[k] < nums[j] < nums[l].
    - When i = 0, j = 1, k = 2, and l = 4, nums[i] < nums[k] < nums[j] < nums[l]. 
    There are no other quadruplets, so we return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 0
    **Explanation:** There exists only one quadruplet with i = 0, j = 1, k = 2, l = 3, but since nums[j] < nums[k], we return 0.
    

**Constraints:**

  * `4 <= nums.length <= 4000`
  * `1 <= nums[i] <= nums.length`
  * All the integers of `nums` are **unique**. `nums` is a permutation.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2552_CountIncreasingQuadruplets_Approach1_test.py`](../../../../../../test/python/trees/lc_2552_count_increasing_quadruplets/Solution2552_CountIncreasingQuadruplets_Approach1_test.py) · [`Solution2552_CountIncreasingQuadruplets_Approach2_test.py`](../../../../../../test/python/trees/lc_2552_count_increasing_quadruplets/Solution2552_CountIncreasingQuadruplets_Approach2_test.py) · [`Solution2552_CountIncreasingQuadruplets_Approach3_test.py`](../../../../../../test/python/trees/lc_2552_count_increasing_quadruplets/Solution2552_CountIncreasingQuadruplets_Approach3_test.py)

### 🐍 Python 1: [C++|Java|Python3] Cleanest Code with Clarification O(n^2) — [`Solution2552_CountIncreasingQuadruplets_Approach1.py`](./Solution2552_CountIncreasingQuadruplets_Approach1.py)

#### 📝 Explanation

**Intuition**

The crux of this problem is to identify and count increasing quadruplets. To simplify the problem, let's break it down to count the **132 triplets** first, then leverage them to count **1324 quadruplets**.

1. **132 Triplet**: A triplet (i, j, k) that satisfies the condition `i < j < k` and `nums[i] < nums[k] < nums[j]`.

2. **1324 Quadruplet**: A quadruplet (i, j, k, l) that meets the criteria `i < j < k < l` and `nums[i] < nums[k] < nums[j] < nums[l]`.

**Approach**

We maintain an array `cnt` where `cnt[j]` stores the **count** of 132 triplets that using the current index number as the role `3` (index `j`) to construct 132 triplets. (*For example: if we have an array [1, 3, 2], there is only one 132 triplets in the list, the cnt array should looks like [0, 1, 0].*)

Assume we have already constructed a `cnt` for a prefix subarray of the `nums` array, we can introduce a new value `l` in `num` immidiately after the prefix, then iterate all previous stored `cnt[j]` (132 pattern counts); if `nums[l] > nums[j]`, they can form valid 1324 quadruplet patterns, thus we add `cnt[j]` into total 1324 counts.

To finalize our approach, we will iteratively introduce a new value `l` and works on the prefix array before it to count 1324 patterns. While iterating the index `j`, we also update `cnt[j]` by keeping track of the amount of numbers smaller than the current new value (`l`) in front of `j`, defined as `previous_small`. If `nums[l] < nums[j]`, the new value (`l`) is a potential `k` for `j` to form 132 triplets, and `previous_small` is the number of unique 132 triplets they can form together, so add `previous_small` to `cnt[j]`.

Note that in code, $i$ is actually `j`, $j$ is actually `l`, relate to above explanation.

**Complexity**

- Time complexity: $O(n^2)$

- Space complexity: $O(n)$

**Lets do some Simulation**

**Please Vote Up if this helps ;D**

_Explanation source: [original post](https://leetcode.com/problems/count-increasing-quadruplets/solutions/3111697/)_

```python
class Solution2552_CountIncreasingQuadruplets_Approach1:
    def countQuadruplets(self, nums: List[int]) -> int:
        n = len(nums)
        cnt = [0] * n
        ans = 0
        for j in range(n):
            prev_small = 0
            for i in range(j):
                if nums[j] > nums[i]:
                    prev_small += 1
                    ans += cnt[i]
                elif nums[j] < nums[i]:
                    cnt[i] += prev_small
        return ans
```

### 🐍 Python 2: 🔥BEATS 90% 🎯 |✨SUPER EASY FOR BEGINNERS 👏 — [`Solution2552_CountIncreasingQuadruplets_Approach2.py`](./Solution2552_CountIncreasingQuadruplets_Approach2.py)

```python
class Solution2552_CountIncreasingQuadruplets_Approach2:
    def countQuadruplets(self, nums: List[int]) -> int:
        n = len(nums)
        peakCount = [0] * n
        ans = 0
        for i in range(n):
            smaller = 0
            for j in range(i):
                if nums[j] < nums[i]:
                    smaller += 1
                    ans += peakCount[j]
                else:
                    peakCount[j] += smaller
        return ans
```

### 🐍 Python 3: Count quadruplets function [USED MEET-IN-THE-MIDDLE, O(N**2)] - Python3 — [`Solution2552_CountIncreasingQuadruplets_Approach3.py`](./Solution2552_CountIncreasingQuadruplets_Approach3.py)

#### 📝 Explanation

---
**Intuition**

Brute-force enumeration of quadruplets is too slow. The pattern depends on choosing a central element `j` and counting valid `i < j < k < l` combinations incrementally by tracking smaller and larger elements to the left and right.

---
**Approach**

* maintain an array `less[k]` to track, for each index `k < j`, how many valid `(i,k)` pairs exist with `nums[i] < nums[k]` for the current `j` ;
* iterate `j` from left to right. For each `j`, scan all `k < j` :
  * if `nums[k] < nums[j]`, increment `prevSmall` (count of elements smaller than `nums[j]`) and add it to `total` via `less[k]` ;
  * if `nums[k] > nums[j]`, update `less[k]` by adding `prevSmall` to store future contributions ;
* this effectively counts all quadruplets `(i, j, k, l)` without explicitly iterating over `i` and `l`.

---
**Complexity**

* **time:** $$O(n^2)$$ — two nested loops over indices.
* **space:** $$O(n)$$ — for the `less` array.

---

_Explanation source: [original post](https://leetcode.com/problems/count-increasing-quadruplets/solutions/7476381/)_

```python
class Solution2552_CountIncreasingQuadruplets_Approach3 :
    def countQuadruplets( self, nums : List[int] ) -> int :
        length = len(nums)
        total = 0
        less = [0] * length
        for jndex in range(length) :
            prevSmall = 0
            for kndex in range(jndex) :
                if nums[kndex] < nums[jndex] :
                    prevSmall += 1
                    total += less[kndex]
                elif nums[kndex] > nums[jndex] :
                    less[kndex] += prevSmall
        return total
```
