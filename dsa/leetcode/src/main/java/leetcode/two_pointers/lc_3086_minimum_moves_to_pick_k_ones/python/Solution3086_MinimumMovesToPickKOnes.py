# Problem: Minimum Moves to Pick K Ones
# Approach: 🚀 [Java/C++/Python] Unified O(N) Sliding Window Median | No Messy Casework 🎯
# Source: https://leetcode.com/problems/minimum-moves-to-pick-k-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3086_MinimumMovesToPickKOnes:
    def minimumMoves(self, nums: List[int], k: int, maxChanges: int) -> int:
        pos = [i for i, v in enumerate(nums) if v == 1]
        m = len(pos)
        pref = [0] * (m + 1)
        for i in range(m):
            pref[i + 1] = pref[i] + pos[i]

        min_size = max(0, k - maxChanges)
        max_size = min(m, k, min_size + 3)
        ans = float('inf')

        for size in range(min_size, max_size + 1):
            if size == 0:
                ans = min(ans, 2 * k)
                continue
            base_cost = 2 * (k - size)
            for l in range(m - size + 1):
                r = l + size - 1
                mid = (l + r) >> 1
                left_sum = (mid - l) * pos[mid] - (pref[mid] - pref[l])
                right_sum = (pref[r + 1] - pref[mid + 1]) - (r - mid) * pos[mid]
                ans = min(ans, base_cost + left_sum + right_sum)

        return ans
