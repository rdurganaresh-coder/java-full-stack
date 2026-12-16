# Problem: Select K Disjoint Special Substrings
# Approach: [Python] Only 26 Starts
# Source: https://leetcode.com/problems/select-k-disjoint-special-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3458_SelectKDisjointSpecialSubstrings_Approach2:
    def maxSubstringLength(self, S: str, K: int) -> bool:
        N = len(S)
        info = {}  # start end
        for i, c in enumerate(S):
            info.setdefault(c, [i, i])
            info[c][1] = i

        intervals = []
        for start, end in info.values():
            i = start
            while i <= end:
                s, e = info[S[i]]
                if e > end:
                    end = e
                if s < start:
                    break
                i += 1
            else:
                if start != 0 or end != N - 1:
                    intervals.append([start, end])

        ans = 0
        floor = -1
        intervals.sort(key=lambda e: e[1])
        for start, end in intervals:
            if start > floor:
                floor = end
                ans += 1
        return ans >= K
