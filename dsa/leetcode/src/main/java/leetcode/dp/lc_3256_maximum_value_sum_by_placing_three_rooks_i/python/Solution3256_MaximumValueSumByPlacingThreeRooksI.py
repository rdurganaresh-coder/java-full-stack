# Problem: Maximum Value Sum by Placing Three Rooks I
# Approach: 🚀 [C++/Python/Java] Optimal O(M * N) Prefix/Suffix Top-3 Pruning | 100% Speed 🔥
# Source: https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3256_MaximumValueSumByPlacingThreeRooksI:
    def maximumValueSum(self, board: List[List[int]]) -> int:
        m, n = len(board), len(board[0])
        row_top = []
        for r in range(m):
            vals = sorted([(board[r][c], c) for c in range(n)], reverse=True)
            row_top.append(vals[:3])

        def merge_top3(a, b):
            comb = sorted(a + b, reverse=True)
            res = []
            seen = set()
            for v, c in comb:
                if c not in seen:
                    seen.add(c)
                    res.append((v, c))
                    if len(res) == 3:
                        break
            return res

        pref = [None] * m
        pref[0] = row_top[0]
        for i in range(1, m):
            pref[i] = merge_top3(pref[i - 1], row_top[i])

        suff = [None] * m
        suff[m - 1] = row_top[m - 1]
        for i in range(m - 2, -1, -1):
            suff[i] = merge_top3(suff[i + 1], row_top[i])

        ans = -float('inf')
        for i in range(1, m - 1):
            for v1, c1 in pref[i - 1]:
                for v2, c2 in row_top[i]:
                    if c2 == c1:
                        continue
                    for v3, c3 in suff[i + 1]:
                        if c3 != c1 and c3 != c2:
                            ans = max(ans, v1 + v2 + v3)
        return ans
