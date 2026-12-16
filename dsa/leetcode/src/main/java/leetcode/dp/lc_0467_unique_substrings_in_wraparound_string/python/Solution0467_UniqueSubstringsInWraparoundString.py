# Problem: Unique Substrings in Wraparound String
# Approach: Python3 | Dynamic Programming | Two Solutions ! | Memoization | Tabulation 🔥🔥🔥
# Source: https://leetcode.com/problems/unique-substrings-in-wraparound-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0467_UniqueSubstringsInWraparoundString:
    """My Recursive Memoization Solution"""
    def findSubstringInWraproundString(self, s: str) -> int:
        n = len(s)

        def dp(i, memo: dict):
            if i == 0:
                return 1
            if i not in memo:
                if (ord(s[i]) - ord(s[i - 1])) % 26 == 1:
                    memo[i] = dp(i - 1, memo) + 1
                else:
                    memo[i] = 1
            return memo[i]

        memo_dict = {}
        best = {}
        for j in range(n):
            if s[j] not in best:
                best[s[j]] = 0
            best[s[j]] = max(best[s[j]], dp(j, memo_dict))
        return sum(best[i] for i in best)
