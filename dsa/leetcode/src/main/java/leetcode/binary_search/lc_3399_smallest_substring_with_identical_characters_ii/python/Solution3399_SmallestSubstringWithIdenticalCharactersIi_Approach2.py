# Problem: Smallest Substring With Identical Characters II
# Approach: [Python] Binary Search
# Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2:
    def minLength(self, S: str, K: int) -> int:
        N = len(S)
        alt = sum(int(c) ^ (i&1) for i, c in enumerate(S))
        if min(alt, N - alt) <= K:
            return 1

        A = [len(list(g)) for k, g in groupby(S)]
        def possible(length):
            return sum(w // (length + 1) for w in A) <= K
        return bisect_right(range(N + 1), 0, 2, N, key=possible)
