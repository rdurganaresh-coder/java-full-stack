# Problem: Maximum Sum With at Most K Elements
# Approach: Easy Solution using Heap 
# Source: https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3462_MaximumSumWithAtMostKElements_Approach2:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:
        temp = []
        for i in range(len(grid)):
            largest_elements = heapq.nlargest(limits[i], grid[i])
            temp.extend(largest_elements)
            #print(temp)
        maxx = heapq.nlargest(k, temp)
        return sum(maxx)
