# Problem: Maximum Coins From K Consecutive Bags
# Approach: [Python] Sliding Window
# Source: https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2:
    def maximumCoins(self, A: List[List[int]], K: int) -> int:
        N = len(A)

        # Solve for all I with I.left = A[i].left
        def solve(A):
            A.sort()
            ans = window = j = 0

            # We are considering interval I = [l..l+K-1]
            for i, (l, r, c) in enumerate(A):
                # A[j] is fully in I
                while j + 1 < N and A[j + 1][0] < l + K:
                    lj, rj, cj = A[j]
                    window += (rj - lj + 1) * cj
                    j += 1

                # A[j] may be partially in I
                extra = 0
                if j < N and A[j][0] < l + K:
                    rightmost = min(l + K - 1, A[j][1])
                    length = rightmost - A[j][0] + 1
                    extra = length * A[j][2]

                ans = max(ans, window + extra)
                window -= (r - l + 1) * c

            return ans

        ans = solve(A)
        for i, (l, r, c) in enumerate(A):
            A[i] = [-r, -l, c]
        ans = max(ans, solve(A))
        return ans
