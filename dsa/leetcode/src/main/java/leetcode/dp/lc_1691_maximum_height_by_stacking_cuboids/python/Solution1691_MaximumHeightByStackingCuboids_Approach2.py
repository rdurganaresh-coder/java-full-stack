# Problem: Maximum Height by Stacking Cuboids
# Approach: [Python/C++/C/Java] Sort, Normalize, Stack
# Source: https://leetcode.com/problems/maximum-height-by-stacking-cuboids/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1691_MaximumHeightByStackingCuboids_Approach2:
    def maxHeight(self, cuboids: List[List[int]]) -> int:
        """
        Compute the maximum possible stacked height of cuboids.
        Each cuboid can be rotated arbitrarily; hence each cuboid's
        dimensions are sorted first so orientation is normalized.
        """

        # --- Normalize orientation of each cuboid ---
        for cuboid in cuboids:
            cuboid.sort()

        # --- Sort cuboids lexicographically ---
        # This ensures a consistent order for DP stacking checks.
        cuboids.sort()
        n = len(cuboids)

        # --- DP initialization ---
        # dp[i] = maximum stack height with cuboid i on top
        dp = [cuboid[2] for cuboid in cuboids]

        # --- Dynamic programming transition ---
        for i in range(n):
            for j in range(i):
                if (
                    cuboids[j][0] <= cuboids[i][0]
                    and cuboids[j][1] <= cuboids[i][1]
                    and cuboids[j][2] <= cuboids[i][2]
                ):
                    dp[i] = max(dp[i], dp[j] + cuboids[i][2])

        return max(dp, default=0)
