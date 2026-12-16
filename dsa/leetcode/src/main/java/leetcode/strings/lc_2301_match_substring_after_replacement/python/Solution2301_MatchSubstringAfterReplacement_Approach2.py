# Problem: Match Substring After Replacement
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/match-substring-after-replacement/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2301_MatchSubstringAfterReplacement_Approach2:
    def matchReplacement(self, s: str, sub: str, mappings: List[List[str]]) -> bool:
        def idx(c):
            if '0' <= c <= '9':
                return ord(c) - ord('0')
            if 'A' <= c <= 'Z':
                return ord(c) - ord('A') + 10
            return ord(c) - ord('a') + 36

        n, m = len(s), len(sub)
        allowed = [1 << i for i in range(62)]

        for a, b in mappings:
            allowed[idx(a)] |= 1 << idx(b)

        for i in range(n - m + 1):
            for j in range(m):
                if not (allowed[idx(sub[j])] & (1 << idx(s[i + j]))):
                    break
                if j == m - 1:
                    return True

        return False
