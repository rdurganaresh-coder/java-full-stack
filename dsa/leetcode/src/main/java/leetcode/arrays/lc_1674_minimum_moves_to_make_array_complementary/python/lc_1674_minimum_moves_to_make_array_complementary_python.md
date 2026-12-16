[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1674 — Minimum Moves to Make Array Complementary (Python)

## 📖 Problem Statement

You are given an integer array `nums` of **even** length `n` and an integer `limit`. In one move, you can replace any integer from `nums` with another integer between `1` and `limit`, inclusive.

The array `nums` is **complementary** if for all indices `i` (**0-indexed**), `nums[i] + nums[n - 1 - i]` equals the same number. For example, the array `[1,2,3,4]` is complementary because for all indices `i`, `nums[i] + nums[n - 1 - i] = 5`.

Return the _**minimum** number of moves required to make _`nums` _**complementary**_.

**Example 1:**
    
    
    **Input:** nums = [1,2,4,3], limit = 4
    **Output:** 1
    **Explanation:** In 1 move, you can change nums to [1,2,_2_ ,3] (underlined elements are changed).
    nums[0] + nums[3] = 1 + 3 = 4.
    nums[1] + nums[2] = 2 + 2 = 4.
    nums[2] + nums[1] = 2 + 2 = 4.
    nums[3] + nums[0] = 3 + 1 = 4.
    Therefore, nums[i] + nums[n-1-i] = 4 for every i, so nums is complementary.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,2,1], limit = 2
    **Output:** 2
    **Explanation:** In 2 moves, you can change nums to [_2_ ,2,2,_2_]. You cannot change any number to 3 since 3 > limit.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,2], limit = 2
    **Output:** 0
    **Explanation:** nums is already complementary.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 10^5`
  * `1 <= nums[i] <= limit <= 10^5`
  * `n` is even.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach1_test.py`](../../../../../../test/python/arrays/lc_1674_minimum_moves_to_make_array_complementary/Solution1674_MinimumMovesToMakeArrayComplementary_Approach1_test.py) · [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach2_test.py`](../../../../../../test/python/arrays/lc_1674_minimum_moves_to_make_array_complementary/Solution1674_MinimumMovesToMakeArrayComplementary_Approach2_test.py) · [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach3_test.py`](../../../../../../test/python/arrays/lc_1674_minimum_moves_to_make_array_complementary/Solution1674_MinimumMovesToMakeArrayComplementary_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach1.py`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach1.py)

```python
class Solution1674_MinimumMovesToMakeArrayComplementary_Approach1:
    def minMoves(self, nums: List[int], limit: int) -> int:
        n = len(nums)
        diff = [0] * (2 * limit + 2)

        for i in range(n // 2):
            a = min(nums[i], nums[n - 1 - i])
            b = max(nums[i], nums[n - 1 - i])

            diff[2] += 2
            diff[a + 1] -= 1
            diff[a + b] -= 1
            diff[a + b + 1] += 1
            diff[b + limit + 1] += 1

        min_ops = n
        current_ops = 0

        for c in range(2, 2 * limit + 1):
            current_ops += diff[c]
            if current_ops < min_ops:
                min_ops = current_ops

        return min_ops
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach2.py`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach2.py)

```python
class Solution1674_MinimumMovesToMakeArrayComplementary_Approach2:
    def minMoves(self, nums: List[int], limit: int) -> int:
        n = len(nums)
        sum_count = Counter()
        min_arr = []
        max_arr = []

        for i in range(n // 2):
            a = min(nums[i], nums[n - 1 - i])
            b = max(nums[i], nums[n - 1 - i])

            sum_count[a + b] += 1
            min_arr.append(a)
            max_arr.append(b)

        min_arr.sort()
        max_arr.sort()

        min_ops = n

        for c in range(2, 2 * limit + 1):
            add_left = n // 2 - bisect_left(min_arr, c)
            add_right = bisect_left(max_arr, c - limit)

            current_ops = n // 2 + add_left + add_right - sum_count[c]
            min_ops = min(min_ops, current_ops)

        return min_ops
```

### 🐍 Python 3: difference array + prefix sum | video solution available — [`Solution1674_MinimumMovesToMakeArrayComplementary_Approach3.py`](./Solution1674_MinimumMovesToMakeArrayComplementary_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. for every pair (a,b) we have three possibilities of a target
2. target range: [2, 2*limit]
3. case 1: 0 moves
target = a+b , then no change is required
4. case 2: 1 move
targets in range [1+ min(a,b), limit + max(a,b)] can be reached in 1 move either by changing a or b
5. case 3: 2 moves
rest of all the targets require 2 moves
6. for every pair,
- all sums initially require 2 moves
- one continuous range improves to 1 move
- one exact sum improves further to 0 moves
7. so to update these range efficiently we use difference array
8. then apply prefix sum on the difference array that will give us the total number of moves for each target sum
9. we take the minimum move as the answer.

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/solutions/8206912/)_

```python
class Solution1674_MinimumMovesToMakeArrayComplementary_Approach3:
    def minMoves(self, nums: List[int], limit: int) -> int:
        n = len(nums)

        # difference array
        diff = [0] * (2 * limit + 2)

        for i in range(n // 2):
            a = nums[i]
            b = nums[n - 1 - i]

            low = min(a, b) + 1
            high = max(a, b) + limit

            total = a + b

            # initially all sums need 2 moves
            diff[2] += 2
            diff[2 * limit + 1] -= 2

            # one move range
            diff[low] -= 1
            diff[high + 1] += 1

            # exact sum needs 0 move
            diff[total] -= 1
            diff[total + 1] += 1

        ans = float('inf')
        moves = 0

        # calculate prefix sum
        for target in range(2, 2 * limit + 1):
            moves += diff[target]
            ans = min(ans, moves)

        return ans
```
