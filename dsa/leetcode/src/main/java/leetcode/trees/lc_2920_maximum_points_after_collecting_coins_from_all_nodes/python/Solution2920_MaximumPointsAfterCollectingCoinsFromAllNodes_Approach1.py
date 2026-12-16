# Problem: Maximum Points After Collecting Coins From All Nodes
# Approach: Graph + Matrix [EXPLAINED]
# Source: https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1:
    def __init__(self):
        self.dp = None

    def ch(self, h, i, k, f, v, c):
        if f >= 15:
            return 0
        if self.dp[i][f] is not None:
            return self.dp[i][f]
        v[i] = 1
        a = c[i] // (1 << f)
        b = c[i] // (1 << (f - 1)) - k
        for j in h.get(i, []):
            if v[j] == 0:
                a += self.ch(h, j, k, f + 1, v, c)
        for j in h.get(i, []):
            if v[j] == 0:
                b += self.ch(h, j, k, f, v, c)
        v[i] = 0
        self.dp[i][f] = max(a, b)
        return self.dp[i][f]

    def maximumPoints(self, edges, coins, k):
        h = {}
        for a in edges:
            if a[0] not in h:
                h[a[0]] = []
            if a[1] not in h:
                h[a[1]] = []
            h[a[0]].append(a[1])
            h[a[1]].append(a[0])

        self.dp = [[None] * 15 for _ in range(len(h))]
        v = [0] * len(h)
        return self.ch(h, 0, k, 1, v, coins)
