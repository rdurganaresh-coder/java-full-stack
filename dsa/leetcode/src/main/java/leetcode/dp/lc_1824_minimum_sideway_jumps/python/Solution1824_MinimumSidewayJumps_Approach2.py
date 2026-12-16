# Problem: Minimum Sideway Jumps
# Approach: ❌DP | ❌Recursion | ❌Memoization : 🧠 Simply Traversing Backwards [very intuitive]
# Source: https://leetcode.com/problems/minimum-sideway-jumps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1824_MinimumSidewayJumps_Approach2:
    def minSideJumps(self, obstacles):
        moves = 0
        blocked = set()

        for i in range(len(obstacles) - 1, -1, -1):
            if obstacles[i] == 0:
                continue

            blocked.add(obstacles[i])

            if len(blocked) == 3:
                moves += 1
                blocked.clear()
                blocked.add(obstacles[i])

                # Add the previous obstacle (if it exists) to maintain continuity
                if i + 1 < len(obstacles) and obstacles[i + 1] != 0:
                    blocked.add(obstacles[i + 1])

        if 2 in blocked:
            moves += 1

        return moves
