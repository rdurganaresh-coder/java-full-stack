# Problem: Minimum Moves to Get a Peaceful Board
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-moves-to-get-a-peaceful-board/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1:
    def minMoves(self, rooks):
        min_moves = 0

        rooks.sort(key=lambda x: x[0])
        # Moves required to place rooks in each row
        for i in range(len(rooks)):
            min_moves += abs(i - rooks[i][0])

        rooks.sort(key=lambda x: x[1])
        # Moves required to place rooks in each column
        for i in range(len(rooks)):
            min_moves += abs(i - rooks[i][1])

        return min_moves
