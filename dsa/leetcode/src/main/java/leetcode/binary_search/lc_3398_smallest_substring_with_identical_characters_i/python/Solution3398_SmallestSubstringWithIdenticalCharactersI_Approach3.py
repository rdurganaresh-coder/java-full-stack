# Problem: Smallest Substring With Identical Characters I
# Approach: [Python] Simple binary search with explanation, check k = 1
# Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3:
    def minLength(self, s: str, numOps: int) -> int:
        N = len(s)
        groups = [len(list(group)) for _, group in itertools.groupby(s)]
        heap = [-l for l in groups]

        pos = [str(i%2) for i in range(N)]
        neg = [str((i+1)%2) for i in range(N)]
        for cmp in [pos, neg]:
            if sum([a == b for a, b in zip(cmp, list(s))]) <= numOps:
                return 1

        def valid(k):
            return sum([a//(k+1) for a in groups]) <= numOps

        left, right = 0, N
        while left < right:
            mid = left + (right - left) // 2
            if valid(mid):
                right = mid
            else:
                left = mid + 1
        return max(2, left)
