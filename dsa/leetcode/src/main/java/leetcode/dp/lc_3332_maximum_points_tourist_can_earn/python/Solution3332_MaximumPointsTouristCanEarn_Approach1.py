# Problem: Maximum Points Tourist Can Earn
# Approach: Python3 || 8 lines, dp  || T/S: 99% / 84%
# Source: https://leetcode.com/problems/maximum-points-tourist-can-earn/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3332_MaximumPointsTouristCanEarn_Approach1:
    def maxScore(self, n: int, k: int, stayScore  : List[List[int]], 
                                       travelScore: List[List[int]]) -> int:

        curr, prev = [0] * n, [0] * n

        for day in range(k-1, -1, -1):

            for city in range(n):
                move = max(map(sum, zip(prev, travelScore[city])))
                stay = max(curr[city], prev[city] + stayScore[day][city])

                curr[city] = max(move, stay)

            prev, curr = curr, prev

        return max(prev)
