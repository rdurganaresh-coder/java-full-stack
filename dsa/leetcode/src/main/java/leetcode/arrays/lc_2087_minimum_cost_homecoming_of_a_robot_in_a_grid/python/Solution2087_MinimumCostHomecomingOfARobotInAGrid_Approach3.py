# Problem: Minimum Cost Homecoming of a Robot in a Grid
# Approach: 2087. Minimum Cost Homecoming of a Robot in a Grid - Solution
# Source: https://leetcode.com/problems/minimum-cost-homecoming-of-a-robot-in-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3:
    def minCost(self, startPos, homePos, rowCosts, colCosts):
        x1, y1 = startPos
        x2, y2 = homePos
        cost = 0

        # Move in rows
        if x2 > x1:
            for i in range(x1 + 1, x2 + 1):
                cost += rowCosts[i]
        else:
            for i in range(x1 - 1, x2 - 1, -1):
                cost += rowCosts[i]

        # Move in columns
        if y2 > y1:
            for i in range(y1 + 1, y2 + 1):
                cost += colCosts[i]
        else:
            for i in range(y1 - 1, y2 - 1, -1):
                cost += colCosts[i]

        return cost
