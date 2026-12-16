[← Back to Dynamic Programming](../../README.md)

# 🧩 #3376 — Minimum Time to Break Locks I (Python)

## 📖 Problem Statement

Bob is stuck in a dungeon and must break `n` locks, each requiring some amount of **energy** to break. The required energy for each lock is stored in an array called `strength` where `strength[i]` indicates the energy needed to break the `i^th` lock.

To break a lock, Bob uses a sword with the following characteristics:

  * The initial energy of the sword is 0.
  * The initial factor `x` by which the energy of the sword increases is 1.
  * Every minute, the energy of the sword increases by the current factor `x`.
  * To break the `i^th` lock, the energy of the sword must reach **at least** `strength[i]`.
  * After breaking a lock, the energy of the sword resets to 0, and the factor `x` increases by a given value `k`.



Your task is to determine the **minimum** time in minutes required for Bob to break all `n` locks and escape the dungeon.

Return the **minimum** time required for Bob to break all `n` locks.

**Example 1:**

**Input:** strength = [3,4,1], k = 1

**Output:** 4

**Explanation:**

Time | Energy | x | Action | Updated x  
---|---|---|---|---  
0 | 0 | 1 | Nothing | 1  
1 | 1 | 1 | Break 3^rd Lock | 2  
2 | 2 | 2 | Nothing | 2  
3 | 4 | 2 | Break 2^nd Lock | 3  
4 | 3 | 3 | Break 1^st Lock | 3  
  
The locks cannot be broken in less than 4 minutes; thus, the answer is 4.

**Example 2:**

**Input:** strength = [2,5,4], k = 2

**Output:** 5

**Explanation:**

Time | Energy | x | Action | Updated x  
---|---|---|---|---  
0 | 0 | 1 | Nothing | 1  
1 | 1 | 1 | Nothing | 1  
2 | 2 | 1 | Break 1^st Lock | 3  
3 | 3 | 3 | Nothing | 3  
4 | 6 | 3 | Break 2^n^d Lock | 5  
5 | 5 | 5 | Break 3^r^d Lock | 7  
  
The locks cannot be broken in less than 5 minutes; thus, the answer is 5.

**Constraints:**

  * `n == strength.length`
  * `1 <= n <= 8`
  * `1 <= k <= 10`
  * `1 <= strength[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3376_MinimumTimeToBreakLocksI_Approach1_test.py`](../../../../../../test/python/dp/lc_3376_minimum_time_to_break_locks_i/Solution3376_MinimumTimeToBreakLocksI_Approach1_test.py) · [`Solution3376_MinimumTimeToBreakLocksI_Approach2_test.py`](../../../../../../test/python/dp/lc_3376_minimum_time_to_break_locks_i/Solution3376_MinimumTimeToBreakLocksI_Approach2_test.py)

### 🐍 Python 1: Python3 || 8 lines, mask and recursion  || T/S: 93% / 51% — [`Solution3376_MinimumTimeToBreakLocksI_Approach1.py`](./Solution3376_MinimumTimeToBreakLocksI_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimum-time-to-break-locks-i/submissions/1472949315/](https://leetcode.com/problems/minimum-time-to-break-locks-i/submissions/1472949315/)

I could be wrong, but I think that time complexity is *O*(*N* * 2^ *N*)) and space complexity is *O*(*N* * 2^ *N*)), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-break-locks-i/solutions/6124000/)_

```python
class Solution3376_MinimumTimeToBreakLocksI_Approach1:
    def findMinimumTime(self, strength: List[int], k: int, x = 1) -> int:

        @lru_cache(None)
        def minTime(x: int, mask: int, mn = inf)-> int:

            if mask.bit_count() == n: return 0

            time = []

            for i, s in enumerate(strength):
                if mask & (1 << i): continue

                time.append(ceil(s / x) + minTime(x + k, mask | (1 << i)))

            return min(time)


        n = len(strength)

        return minTime(x, 0)
```

### 🐍 Python 2: BFS + Bit Mask — [`Solution3376_MinimumTimeToBreakLocksI_Approach2.py`](./Solution3376_MinimumTimeToBreakLocksI_Approach2.py)

#### 📝 Explanation

**Intuition**

At any point, the only information that matters is:

- which locks have already been broken, and
- the total time spent so far.

After breaking `m` locks, the sword's power multiplier becomes `1 + m * k`. From that state, we can choose any remaining lock as the next one to break. Since the number of locks is small, we can represent the broken locks using a bitmask and explore every possible ordering.

**Approach**

- Sort the strength array (optional, but helps reach good solutions earlier).
- Represent the set of broken locks using a bitmask.
- Initialize the BFS queue by choosing each lock as the first lock to break.
- For every state:
    - Let used be the number of broken locks (bit_count()).
    - The current multiplier is 1 + used * k.
    - Try breaking every remaining lock.
    - The additional time required is ceil(strength[i] / multiplier).
    - Push the new state into the queue.
- Track the minimum total time whenever all locks have been broken.
- Prune states whose current time is already greater than the best answer found.

**Complexity**

- Time complexity: `O(n² * 2ⁿ)`
There are 2ⁿ possible masks, and from each mask we may try up to n remaining locks. Since multiple paths can reach the same mask in this BFS implementation, the practical runtime is higher than an optimized DP solution.

- Space complexity: `O(n * 2ⁿ)`
The queue can contain exponentially many states in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-break-locks-i/solutions/8431917/)_

```python
from collections import deque

class Solution3376_MinimumTimeToBreakLocksI_Approach2:
    def findMinimumTime(self, strength: List[int], k: int) -> int:
        n = len(strength)
        strength.sort()
        queue = deque()
        # mask, currentTime
        for i in range(n):
            mask = 1 << i
            queue.append((mask, strength[i]))            
        ans = float("inf")
        while queue:
            mask, currTime = queue.popleft()
            used = mask.bit_count()
            if used == n:
                ans = min(ans, currTime)
                continue
            multiplier = 1 + used * k
            for i in range(n):
                if not (mask & (1 << i)):
                    newTime = currTime + math.ceil(strength[i] / multiplier)
                    if newTime < ans:
                        queue.append((mask | (1 << i), newTime))
        return ans
```
