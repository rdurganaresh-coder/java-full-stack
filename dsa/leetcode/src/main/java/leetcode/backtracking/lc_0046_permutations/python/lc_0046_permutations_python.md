[← Back to Backtracking](../../README.md)

# 🧩 #46 — Permutations (Python)

## 📖 Problem Statement

Given an array `nums` of distinct integers, return all the possible permutations. You can return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
    

**Example 2:**
    
    
    **Input:** nums = [0,1]
    **Output:** [[0,1],[1,0]]
    

**Example 3:**
    
    
    **Input:** nums = [1]
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= nums.length <= 6`
  * `-10 <= nums[i] <= 10`
  * All the integers of `nums` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0046_Permutations_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0046_permutations/Solution0046_Permutations_Approach1_test.py) · [`Solution0046_Permutations_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0046_permutations/Solution0046_Permutations_Approach2_test.py)

### 🐍 Python 1: 🔥MOST OPTIMAL APPROACH : swapping || BEATS 100% ✅|| Beginner friendly Code👑 — [`Solution0046_Permutations_Approach1.py`](./Solution0046_Permutations_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

In permutations, we're trying to find all possible arrangements of a given array.
**Think of it like a tournament 🎯 — each position i is being "fought for" by the remaining contenders j.**

1. 🥇 **i** is the current index we're fixing (like** the spot to conquer**)
2. ⚔️ **j** are the contenders **fighting to take that spot**
      Contenders are always within the range : **i<= j <nums.size()**
3. In this approach we only use a **result vector(res)** to store result.

**🛠️ Approach**

We use backtracking with in-place swapping 🔁 to generate all permutations.

Start from index i = 0

For each index j from i to n - 1:

🔄 Swap nums[i] and nums[j] to put j in the i-th spot

🔁 Recurse for the next index (i + 1)

↩️ Backtrack: swap back to restore the original state

This way, every possible element gets its turn at each position.

**RECURSION TREE**

**EXPLANATION**

We call perms(0, res, [1,2,3])
So i = 0, we’re deciding the 1st place

**🎯 Level 1: Fighting for 1st place (i=0)**

Contenders = 1, 2, 3
We loop j = 0 to 2:

j = 0 → swap(0,0): no change [1,2,3] → winner = 1

j = 1 → swap(0,1): [2,1,3] → winner = 2

j = 2 → swap(0,2): [3,2,1] → winner = 3

So, 3 recursive paths open here 👇

                            i=0
                        /    |    \
                  [1,2,3] [2,1,3] [3,2,1]

**🎯 Level 2: Fighting for 2nd place (i=1)**
For [1,2,3]
Contenders = 2, 3

j = 1 → swap(1,1): [1,2,3] → 2 wins

j = 2 → swap(1,2): [1,3,2] → 3 wins

For [2,1,3]
Contenders = 1, 3

j = 1 → [2,1,3] → 1 wins

j = 2 → [2,3,1] → 3 wins

For [3,2,1]
Contenders = 2, 1

j = 1 → [3,2,1] → 2 wins

j = 2 → [3,1,2] → 1 wins

                            i=0
                        /     |     \
                 [1,2,3] [2,1,3] [3,2,1]
                 /     \    /    \   /    \
           [1,2,3][1,3,2][2,1,3][2,3,1][3,2,1][3,1,2]

**🎯 Level 3: Fighting for 3rd place (i=2)**
Only 1 contender left each time, so:

We swap(i, i) (no change)

We push to result

Like:

[1,2,3] → ✅ push

[1,3,2] → ✅ push

[2,1,3] → ✅ push

[2,3,1] → ✅ push

[3,2,1] → ✅ push

[3,1,2] → ✅ push

**🌟 Final Result**

**All 6 permutations:**

[1, 2, 3]
[1, 3, 2]
[2, 1, 3]
[2, 3, 1]
[3, 2, 1]
[3, 1, 2]

**⏱️ Complexity**

- **Time complexity: O(n⋅n!)**

There are n! permutations, and each one takes O(n) time to copy into the result list.

- **Space complexity: O(n) (excluding output)**

For the recursion stack in the worst case.

**PLS UPVOTE : I HAVE A FAMILY TO FEED 😭**

_Explanation source: [original post](https://leetcode.com/problems/permutations/solutions/6914844/)_

```python
class Solution0046_Permutations_Approach1:
    def permute(self, nums):
        res = []

        def perms(i):
            if i == len(nums):
                res.append(nums[:])
                return
            for j in range(i, len(nums)):
                nums[i], nums[j] = nums[j], nums[i]
                perms(i + 1)
                nums[i], nums[j] = nums[j], nums[i]

        perms(0)
        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0046_Permutations_Approach2.py`](./Solution0046_Permutations_Approach2.py)

```python
class Solution0046_Permutations_Approach2:
    def permute(self, nums: List[int]) -> List[List[int]]:
        res = []

        # base case
        if len(nums) == 1:
            return [nums[:]]  # nums[:] is a deep copy

        for i in range(len(nums)):
            n = nums.pop(0)
            perms = self.permute(nums)

            for perm in perms:
                perm.append(n)
            res.extend(perms)
            nums.append(n)
        return res
```
