[← Back to Dynamic Programming](../../README.md)

# 🧩 #996 — Number of Squareful Arrays (Python)

## 📖 Problem Statement

An array is **squareful** if the sum of every pair of adjacent elements is a **perfect square**.

Given an integer array nums, return _the number of permutations of_`nums` _that are**squareful**_.

Two permutations `perm1` and `perm2` are different if there is some index `i` such that `perm1[i] != perm2[i]`.

**Example 1:**
    
    
    **Input:** nums = [1,17,8]
    **Output:** 2
    **Explanation:** [1,8,17] and [17,8,1] are the valid permutations.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2]
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 12`
  * `0 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0996_NumberOfSquarefulArrays_Approach1_test.py`](../../../../../../test/python/dp/lc_0996_number_of_squareful_arrays/Solution0996_NumberOfSquarefulArrays_Approach1_test.py) · [`Solution0996_NumberOfSquarefulArrays_Approach2_test.py`](../../../../../../test/python/dp/lc_0996_number_of_squareful_arrays/Solution0996_NumberOfSquarefulArrays_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution0996_NumberOfSquarefulArrays_Approach1.py`](./Solution0996_NumberOfSquarefulArrays_Approach1.py)

```python
class Solution0996_NumberOfSquarefulArrays_Approach1:
  def numSquarefulPerms(self, nums: List[int]) -> int:
    ans = 0
    used = [False] * len(nums)

    def isSquare(num: int) -> bool:
      root = int(math.sqrt(num))
      return root * root == num

    def dfs(path: List[int]) -> None:
      nonlocal ans
      if len(path) > 1 and not isSquare(path[-1] + path[-2]):
        return
      if len(path) == len(nums):
        ans += 1
        return

      for i, a in enumerate(nums):
        if used[i]:
          continue
        if i > 0 and nums[i] == nums[i - 1] and not used[i - 1]:
          continue
        used[i] = True
        dfs(path + [a])
        used[i] = False

    nums.sort()
    dfs([])
    return ans
```

### 🐍 Python 2: python backtracking 100/72 T/S — [`Solution0996_NumberOfSquarefulArrays_Approach2.py`](./Solution0996_NumberOfSquarefulArrays_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-squareful-arrays/solutions/8287358/)_

```python
class Solution0996_NumberOfSquarefulArrays_Approach2:
    def numSquarefulPerms(self, nums: List[int]) -> int:
        n = len(nums)
        nums.sort()

        def is_squareful(curr_nums, num):
            if len(curr_nums) == 0:
                return True

            prev_num = curr_nums[-1]
            pair_sum = prev_num + num
            if pair_sum < 0:
                return False

            sqrt_n = math.isqrt(pair_sum)
            return sqrt_n**2 == pair_sum

        def backtrack(nums_mask, curr_nums):
            # base case: reaching the end (used all numbers)
            if nums_mask != 0 and len(curr_nums) == n:
                return 1

            num_squareful_perms = 0
            for idx in range(n):
                num = nums[idx]
                if idx > 0 and nums[idx] == nums[idx - 1] and (nums_mask & (1 << (idx - 1))) == 0:
                    # skip duplicates
                    continue
                if (nums_mask & (1 << idx)) == 0 and is_squareful(curr_nums, num):
                    # if unused and forms a square with adj. number
                    curr_nums.append(num)
                    num_squareful_perms += backtrack(nums_mask | (1 << idx), curr_nums)
                    curr_nums.pop()


            return num_squareful_perms

        return backtrack(0, [])
```
