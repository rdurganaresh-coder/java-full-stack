[← Back to Design & Data Structures](../../README.md)

# 🧩 #2612 — Minimum Reverse Operations (Python)

## 📖 Problem Statement

You are given an integer `n` and an integer `p` representing an array `arr` of length `n` where all elements are set to 0's, except position `p` which is set to 1. You are also given an integer array `banned` containing restricted positions. Perform the following operation on `arr`:

  * Reverse a **subarray** with size `k` if the single 1 is not set to a position in `banned`.



Return an integer array `answer` with `n` results where the `i^th` result is __ the **minimum** number of operations needed to bring the single 1 to position `i` in `arr`, or -1 if it is impossible.

**Example 1:**

**Input:** n = 4, p = 0, banned = [1,2], k = 4

**Output:** [0,-1,-1,1]

**Explanation:**

  * Initially 1 is placed at position 0 so the number of operations we need for position 0 is 0.
  * We can never place 1 on the banned positions, so the answer for positions 1 and 2 is -1.
  * Perform the operation of size 4 to reverse the whole array.
  * After a single operation 1 is at position 3 so the answer for position 3 is 1.



**Example 2:**

**Input:** n = 5, p = 0, banned = [2,4], k = 3

**Output:** [0,-1,-1,-1,-1]

**Explanation:**

  * Initially 1 is placed at position 0 so the number of operations we need for position 0 is 0.
  * We cannot perform the operation on the subarray positions `[0, 2]` because position 2 is in banned.
  * Because 1 cannot be set at position 2, it is impossible to set 1 at other positions in more operations.



**Example 3:**

**Input:** n = 4, p = 2, banned = [0,1,3], k = 1

**Output:** [-1,-1,0,-1]

**Explanation:**

Perform operations of size 1 and 1 never changes its position.

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= p <= n - 1`
  * `0 <= banned.length <= n - 1`
  * `0 <= banned[i] <= n - 1`
  * `1 <= k <= n `
  * `banned[i] != p`
  * all values in `banned` are **unique**

---

## 🐍 Python Solutions

**Python tests:** [`Solution2612_MinimumReverseOperations_test.py`](../../../../../../test/python/design/lc_2612_minimum_reverse_operations/Solution2612_MinimumReverseOperations_test.py)

### 🐍 Python 1: BFS + Boolean array — [`Solution2612_MinimumReverseOperations.py`](./Solution2612_MinimumReverseOperations.py)

#### 📝 Explanation

**Intuition**

Breadth-First Search (BFS) combined with a boolean visited array to track reachable positions.
**Approach**

The problem asks for the minimum number of operations to move the '1' to each possible position i. This is a classic shortest path problem on an unweighted graph, which naturally points to a Breadth-First Search (BFS). We start with the initial position of '1' as our source. Each operation allows us to reverse a subarray of length k, which effectively moves the '1' to a new position. We need to find the minimum number of reversals to reach every target position.
We can initialize a distances array with -1 for all positions, representing unvisited states, and distances[p] (where p is the initial position of '1') to 0. We also need a queue for our BFS, initially containing p. Additionally, we should have a banned set to quickly check if a position is forbidden. As we explore, for each current position curr popped from the queue, we consider all possible reversals of length k that include curr. When we reverse a segment [left, right], the '1' at curr moves to a new position, left + right - curr.

For each potential new position, next_pos, we first check if it's within the valid bounds [0, n-1] and if it's not in the banned set. If it's a valid and allowed position and we haven't visited it before (i.e., distances[next_pos] is -1), we update distances[next_pos] to distances[curr] + 1 and add next_pos to our queue. We continue this process until the queue is empty, at which point distances will contain the minimum operations for all reachable positions, and -1 for unreachable ones.

Let's walk through an example: n = 4, p = 0, banned = [1, 2], k = 4. Initially, the '1' is at position 0. Our distances array is [-1, -1, -1, -1]. We set distances[0] = 0 and our queue is [0].
1. Pop 0. Since k = 4, the only possible reversal including 0 is [0, 3]. If we reverse [0, 3], the '1' at index 0 moves to 0 + 3 - 0 = 3. Position 3 is not banned, and distances[3] is -1. So, distances[3] = distances[0] + 1 = 1, and we add 3 to the queue.
2. The queue is now [3]. Pop 3. Since k = 4, the only possible reversal including 3 is [0, 3]. If we reverse [0, 3], the '1' at index 3 moves to 0 + 3 - 3 = 0. Position 0 has already been visited with a distance of 0, which is not better than our current path of 1, so we don't re-add it.
The queue becomes empty. Our final distances array is [0, -1, -1, 1]. Positions 1 and 2 remain -1 because they are banned. This BFS approach guarantees finding the minimum number of operations because it explores layer by layer, always finding the shortest path first.
**Complexity**

- Time complexity:
O(N * (N - K + 1)
- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/minimum-reverse-operations/solutions/8639725/)_

```python
from collections import deque
from sortedcontainers import SortedList

class Solution2612_MinimumReverseOperations:
    def minReverseOperations(self, n: int, p: int, banned: list[int], k: int) -> list[int]:
        ans = [-1] * n
        ans[p] = 0
        q = deque([p])

        banned_set = set(banned)

        even_indices = SortedList()
        odd_indices = SortedList()

        for i in range(n):
            if i == p or i in banned_set:
                continue
            if i % 2 == 0:
                even_indices.add(i)
            else:
                odd_indices.add(i)

        while q:
            curr = q.popleft()

            # min_start is the smallest index `i` such that reversing [i, i+k-1] moves `curr`
            min_start = max(0, curr - k + 1)
            # max_start is the largest index `i` such that reversing [i, i+k-1] moves `curr`
            max_start = min(n - k, curr)

            # A position `j` can be reached from `curr` if `j = (i + (i + k - 1)) - curr`
            # which simplifies to `j = 2*i + k - 1 - curr`.
            # So `j - curr` must have the same parity as `k - 1`.
            # This means `j` and `curr` must have the same parity if `k` is odd,
            # and different parity if `k` is even.

            # The range of possible `j` values is `2*min_start + k - 1 - curr` to `2*max_start + k - 1 - curr`.
            target_min = 2 * min_start + k - 1 - curr
            target_max = 2 * max_start + k - 1 - curr

            current_target_list = None
            if (curr + (k - 1)) % 2 == 0: # curr and next pos have same parity if k is odd, diff if k is even
                current_target_list = even_indices
            else:
                current_target_list = odd_indices

            # Find elements in current_target_list within [target_min, target_max]

            # Using SortedList's bisect_left and bisect_right is efficient
            idx = current_target_list.bisect_left(target_min)
            to_process = []
            while idx < len(current_target_list) and current_target_list[idx] <= target_max:
                to_process.append(current_target_list[idx])
                idx += 1

            for next_idx in to_process:
                ans[next_idx] = ans[curr] + 1
                q.append(next_idx)
                current_target_list.remove(next_idx)

        return ans
```
