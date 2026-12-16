# Problem: Minimum Reverse Operations
# Approach: BFS + Boolean array
# Source: https://leetcode.com/problems/minimum-reverse-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
