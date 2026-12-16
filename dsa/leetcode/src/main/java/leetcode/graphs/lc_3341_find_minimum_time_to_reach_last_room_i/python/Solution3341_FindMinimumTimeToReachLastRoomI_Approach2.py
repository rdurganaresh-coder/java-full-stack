# Problem: Find Minimum Time to Reach Last Room I
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3341_FindMinimumTimeToReachLastRoomI_Approach2:
    def minTimeToReach(self, moveTime):
        n, m = len(moveTime), len(moveTime[0])
        visited = [[False] * m for _ in range(n)]
        bestTime = [[float('inf')] * m for _ in range(n)]
        directions = [(-1, 0), (0, 1), (1, 0), (0, -1)]
        ans = float('inf')

        def _helper(i, j, time):
            nonlocal ans
            # Prune worse paths
            if time >= bestTime[i][j]:
                return
            bestTime[i][j] = time

            if i == n - 1 and j == m - 1:
                ans = min(ans, time)
                return

            for d in directions:
                x, y = i + d[0], j + d[1]
                if 0 <= x < n and 0 <= y < m and not visited[x][y]:
                    visited[x][y] = True
                    wait = moveTime[x][y]
                    nextTime = wait + 1 if wait > time else time + 1
                    if i == 0 and j == 0 and wait <= time:
                        nextTime = 1 + wait
                    _helper(x, y, nextTime)
                    visited[x][y] = False

        visited[0][0] = True
        _helper(0, 0, 0)
        return ans
