# Problem: Match Substring After Replacement
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/match-substring-after-replacement/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2301_MatchSubstringAfterReplacement_Approach1:
    def matchReplacement(
        self, s: str, sub: str, mappings: List[List[str]]
    ) -> bool:
        n = len(s)
        m = len(sub)
        mapping = defaultdict(set)
        for p in mappings:
            mapping[p[0]].add(p[1])
        for i in range(n - m + 1):
            for j in range(m):
                if s[i + j] != sub[j] and s[i + j] not in mapping[sub[j]]:
                    break
                if j == m - 1:
                    return True
        return False
