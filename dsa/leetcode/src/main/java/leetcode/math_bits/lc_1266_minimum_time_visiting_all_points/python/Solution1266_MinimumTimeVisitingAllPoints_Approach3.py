# Problem: Minimum Time Visiting All Points
# Approach: B K's Solution (Single Pass[O(n) Solution]🎯|| 100% Beats🚀|| All Languages😎)
# Source: https://leetcode.com/problems/minimum-time-visiting-all-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1266_MinimumTimeVisitingAllPoints_Approach3(object):
    def minTimeToVisitAllPoints(self, points):
        ans = 0
        for i in range(1,len(points)):
            ans += max(abs(points[i][0] - points[i - 1][0]), abs(points[i][1] - points[i - 1][1]))
        return ans
