# Problem: Maximum Number of Eaten Apples
# Approach: Python3 | Optimal Greedy + Min Heap Solution🔥🔥🔥
# Source: https://leetcode.com/problems/maximum-number-of-eaten-apples/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1705_MaximumNumberOfEatenApples_Approach1:
    def eatenApples(self, apples: List[int], days: List[int]) -> int:
        heap = []
        n = len(apples)
        res = 0
        day = 0
        while heap or day < n:
            if day < n and apples[day] > 0:
                heapq.heappush(heap, (day + days[day], apples[day]))

            while heap and heap[0][0] <= day:
                heapq.heappop(heap)
            if heap:
                expire, count = heapq.heappop(heap)
                res += 1
                count -= 1
                if count > 0:
                    heapq.heappush(heap, (expire, count))
            day += 1

        return res
