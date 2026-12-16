# Problem: Minimum Cost to Divide Array Into Subarrays
# Approach: [Python] O(N^2) DP, Math trick.  O(N log N) with CHT
# Source: https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3:
    def minimumCost(self, A: List[int], C: List[int], K: int) -> int:
        PA = list(accumulate(A, initial=0))
        PC = list(accumulate(C, initial=0))
        N = len(A)

        @cache
        def dp(i):
            if i == N:
                return 0

            ans = inf
            for j in range(i, N):
                cand = PA[j + 1] * (PC[j + 1] - PC[i])
                cand += K * (PC[-1] - PC[i])
                cand += dp(j + 1)
                ans = min(ans, cand)

            return ans

        return dp(0)
