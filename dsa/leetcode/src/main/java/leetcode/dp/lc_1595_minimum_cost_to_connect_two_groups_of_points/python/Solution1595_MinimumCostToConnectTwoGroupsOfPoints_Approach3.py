# Problem: Minimum Cost to Connect Two Groups of Points
# Approach: DP, bitmasking
# Source: https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach3:

    def __init__(self):
        self.mem = {}

    def findMin(self, cost, i, mask):
        m = len(cost[0])
        if i < 0:
            return 0 if sum(mask) == 0 else 10 ** 9
        if (i, mask) in self.mem:
            return self.mem[(i, mask)]
        ans = 10 ** 9
        arr = list(mask)
        for j in range(m):
            if arr[j] == 1:
                submask = tuple(arr[:j] + [0] + arr[j + 1:])
                ans = min(ans, cost[i][j] + self.findMin(cost, i - 1, submask))
                ans = min(ans, cost[i][j] + self.findMin(cost, i, submask))
        ans  = min(ans, min(cost[i]) + self.findMin(cost, i - 1, mask))
        self.mem[(i, mask)] = ans
        return ans


    def connectTwoGroups(self, cost: list[list[int]]) -> int:
        n, m = len(cost), len(cost[0])
        mask = tuple(1 for i in range(m))
        return self.findMin(cost, n - 1, mask)
