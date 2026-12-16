# Problem: Length of the Longest Increasing Path
# Approach: Python (Simple Binary Search)
# Source: https://leetcode.com/problems/length-of-the-longest-increasing-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3288_LengthOfTheLongestIncreasingPath_Approach2:
    def maxPathLength(self, coordinates, k):
        n = len(coordinates)

        less, greater = [], []

        for i in range(n):
            if coordinates[i][0] < coordinates[k][0] and coordinates[i][1] < coordinates[k][1]:
                less.append(coordinates[i])

            if coordinates[i][0] > coordinates[k][0] and coordinates[i][1] > coordinates[k][1]:
                greater.append(coordinates[i])


        def function(result):
            result.sort(key = lambda x: (x[0],-x[1]))

            ans = [r[1] for r in result]

            res = []

            for i in ans:
                idx = bisect.bisect_left(res,i)

                if idx == len(res):
                    res.append(i)
                else:
                    res[idx] = i 

            return len(res)

        return function(less) + function(greater) + 1
