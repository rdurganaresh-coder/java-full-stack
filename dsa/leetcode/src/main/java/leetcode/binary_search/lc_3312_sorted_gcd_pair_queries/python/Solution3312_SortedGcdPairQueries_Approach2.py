# Problem: Sorted GCD Pair Queries
# Approach: Simple Explanation | Compute GCD Counts | Inclusion-Exclusion | PrefixSum | Binary Search
# Source: https://leetcode.com/problems/sorted-gcd-pair-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3312_SortedGcdPairQueries_Approach2:
    def gcdValues(self, A: list[int], queries: list[int]) -> list[int]:
        mx = max(A)
        freq = [0] * (mx + 1)
        for a in A: 
            freq[a] += 1

        GCD = [0] * (mx + 1)

        for i in range(mx, 0, -1):
            sm = sum(freq[i::i])
            GCD[i] = sm * (sm - 1) // 2 - sum(GCD[i::i])

        GCD = list(accumulate(GCD))

        return [bisect.bisect_right(GCD, q) for q in queries]
