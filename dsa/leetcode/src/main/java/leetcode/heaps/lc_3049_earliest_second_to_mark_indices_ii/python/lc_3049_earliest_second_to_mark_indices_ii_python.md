[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3049 — Earliest Second to Mark Indices II (Python)

## 📖 Problem Statement

You are given two **1-indexed** integer arrays, `nums` and, `changeIndices`, having lengths `n` and `m`, respectively.

Initially, all indices in `nums` are unmarked. Your task is to mark **all** indices in `nums`.

In each second, `s`, in order from `1` to `m` (**inclusive**), you can perform **one** of the following operations:

  * Choose an index `i` in the range `[1, n]` and **decrement** `nums[i]` by `1`.
  * Set `nums[changeIndices[s]]` to any **non-negative** value.
  * Choose an index `i` in the range `[1, n]`, where `nums[i]` is **equal** to `0`, and **mark** index `i`.
  * Do nothing.



Return _an integer denoting the**earliest second** in the range _`[1, m]`_when**all** indices in _`nums` _can be marked by choosing operations optimally, or_`-1` _if it is impossible._

**Example 1:**
    
    
    **Input:** nums = [3,2,3], changeIndices = [1,3,2,2,2,2,3]
    **Output:** 6
    **Explanation:** In this example, we have 7 seconds. The following operations can be performed to mark all indices:
    Second 1: Set nums[changeIndices[1]] to 0. nums becomes [0,2,3].
    Second 2: Set nums[changeIndices[2]] to 0. nums becomes [0,2,0].
    Second 3: Set nums[changeIndices[3]] to 0. nums becomes [0,0,0].
    Second 4: Mark index 1, since nums[1] is equal to 0.
    Second 5: Mark index 2, since nums[2] is equal to 0.
    Second 6: Mark index 3, since nums[3] is equal to 0.
    Now all indices have been marked.
    It can be shown that it is not possible to mark all indices earlier than the 6th second.
    Hence, the answer is 6.
    

**Example 2:**
    
    
    **Input:** nums = [0,0,1,2], changeIndices = [1,2,1,2,1,2,1,2]
    **Output:** 7
    **Explanation:** In this example, we have 8 seconds. The following operations can be performed to mark all indices:
    Second 1: Mark index 1, since nums[1] is equal to 0.
    Second 2: Mark index 2, since nums[2] is equal to 0.
    Second 3: Decrement index 4 by one. nums becomes [0,0,1,1].
    Second 4: Decrement index 4 by one. nums becomes [0,0,1,0].
    Second 5: Decrement index 3 by one. nums becomes [0,0,0,0].
    Second 6: Mark index 3, since nums[3] is equal to 0.
    Second 7: Mark index 4, since nums[4] is equal to 0.
    Now all indices have been marked.
    It can be shown that it is not possible to mark all indices earlier than the 7th second.
    Hence, the answer is 7.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], changeIndices = [1,2,3]
    **Output:** -1
    **Explanation:** In this example, it can be shown that it is impossible to mark all indices, as we don't have enough seconds. 
    Hence, the answer is -1.
    

**Constraints:**

  * `1 <= n == nums.length <= 5000`
  * `0 <= nums[i] <= 10^9`
  * `1 <= m == changeIndices.length <= 5000`
  * `1 <= changeIndices[i] <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3049_EarliestSecondToMarkIndicesIi_test.py`](../../../../../../test/python/heaps/lc_3049_earliest_second_to_mark_indices_ii/Solution3049_EarliestSecondToMarkIndicesIi_test.py)

### 🐍 Python 1: Python hard — [`Solution3049_EarliestSecondToMarkIndicesIi.py`](./Solution3049_EarliestSecondToMarkIndicesIi.py)

```python
class Solution3049_EarliestSecondToMarkIndicesIi:
    def earliestSecondToMarkIndices(self, nums: List[int], changeIndices: List[int]) -> int:
        '''
        N, M <= 5000

        0 <= nums[i] <= 10 **9

        change indices 1 indexed

        want to know the earliest second in [1, m] that all indices in nums cant be marked

        binary search

        -1 is impossible

        we want to mark all indices

        options:
        change any index to index - 1

        set nums[changeIndices[s]] to 0 (we always want to do this)

        mark an index

        do nothing


        '''
        N = len(nums)
        M = len(changeIndices)
        for i in range(M): 
            changeIndices[i] -= 1



        def good(target):


            total = N

            seen = [None] * N

            lookup = {}

            for i in range(target):
                index = changeIndices[i]
                if seen[index] != None or nums[index] == 0:
                    continue

                seen[index] = 1
                lookup[i] = index

            # print(target, seen)
            free = 0
            h = []
            # print(lookup)


            for i in range(target - 1, -1, -1):
                if i not in lookup:
                    free += 1
                    continue

                index = lookup[i]
                x = nums[index]

                heapq.heappush(h, (x, index))
                if free > 0:
                    free -= 1
                else:
                    _, index = heapq.heappop(h)
                    seen[index] = None
                    free += 1

            # print(target, seen)
            # print(h)
            # print(seen)

            # print(total)
            total += len(h)
            for i in range(N):
                if seen[i] == 1:
                    continue
                total += nums[i]
            # print(total)
            # print()

            return total <= target





        l, r = 0, M

        if not good(M):
            return -1

        best = M - 1

        while l <= r:
            mid = (l + r) // 2
            if good(mid):
                best = mid
                r = mid - 1
            else:
                l = mid + 1

        return best
```
