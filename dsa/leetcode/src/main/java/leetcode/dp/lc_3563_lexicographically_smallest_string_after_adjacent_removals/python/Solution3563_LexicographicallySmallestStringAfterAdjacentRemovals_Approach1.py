# Problem: Lexicographically Smallest String After Adjacent Removals
# Approach: [Python] DNC DP, find empty blocks
# Source: https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1:
    def lexicographicallySmallestString(self, S: str) -> str:
        N = len(S)
        A = [ord(c) - ord("a") for c in S]

        @cache
        def empty(i, j):
            # Can S[i..j] be removed completely?
            if i > j:
                return 1
            if abs(A[i] - A[j]) in [1, 25] and empty(i + 1, j - 1):
                return 1
            return any(empty(i, k) and empty(k + 1, j) for k in range(i + 1, j, 2))

        @cache
        def dp(i):
            # Answer for S[i:]
            if i == N:
                return ""
            ans = S[i] + dp(i + 1)
            for j in range(i + 1, N, 2):
                if empty(i, j):
                    ans = min(ans, dp(j + 1))
            return ans

        return dp(0)
