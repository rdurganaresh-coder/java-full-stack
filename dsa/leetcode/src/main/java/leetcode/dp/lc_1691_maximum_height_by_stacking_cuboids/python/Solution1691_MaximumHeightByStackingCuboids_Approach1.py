# Problem: Maximum Height by Stacking Cuboids
# Approach: Maximum Height by Stacking Cuboids — DP & Sorting-Based 3D Stacking Optimization.
# Source: https://leetcode.com/problems/maximum-height-by-stacking-cuboids/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1691_MaximumHeightByStackingCuboids_Approach1:
    def maxHeight(self, cuboids: list[list[int]]) -> int:
        for c in cuboids:
            c.sort()
        cuboids.sort()
        n = len(cuboids)
        dp = [0]*n
        for i in range(n):
            dp[i] = cuboids[i][2]
            for j in range(i):
                if cuboids[j][0] <= cuboids[i][0] and cuboids[j][1] <= cuboids[i][1] and cuboids[j][2] <= cuboids[i][2]:
                    dp[i]=max(dp[i], dp[j]+cuboids[i][2])
        return max(dp)
