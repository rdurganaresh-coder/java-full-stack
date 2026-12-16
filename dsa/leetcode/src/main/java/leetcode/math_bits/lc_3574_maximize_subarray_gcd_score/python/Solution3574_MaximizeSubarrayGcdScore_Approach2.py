# Problem: Maximize Subarray GCD Score
# Approach: [Python] O(N log..) with Ord2 Hunt
# Source: https://leetcode.com/problems/maximize-subarray-gcd-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3574_MaximizeSubarrayGcdScore_Approach2:
    def maxGCDScore(self, A, K):
        N = len(A)
        E = [0] * N
        for i in range(N):
            while A[i] % 2 == 0:
                A[i] //= 2
                E[i] += 1

        locs = [[] for _ in range(30)]
        for i, e in enumerate(E):
            locs[e].append(i)

        ans = 0
        dp = {}
        for j, y in enumerate(A):
            ndp = defaultdict(lambda: [inf, inf])
            ndp[y, E[j]] = [j, j]

            for (g, e), (ia, ib) in dp.items():
                ng = gcd(g, y)
                ne = min(e, E[j])
                row = locs[ne]
                lo = bisect_left(row, ia)
                hi = bisect_right(row, j)
                if hi - lo <= K:
                    ib2 = ia
                else:
                    ib2 = row[hi - K - 1] + 1

                ndp[ng, ne][0] = min(ndp[ng, ne][0], ia)
                ndp[ng, ne][1] = min(ndp[ng, ne][1], ib2)

            dp = ndp
            for (g, e), (ia, ib) in dp.items():
                la = j - ia + 1
                lb = j - ib + 1
                ans = max(ans, g*la << e, g*lb << (e + 1))

        return ans
