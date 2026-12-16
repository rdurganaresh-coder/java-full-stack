# Problem: Avoid Flood in The City
# Approach: Solution Of the day
# Source: https://leetcode.com/problems/avoid-flood-in-the-city/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_right
from sortedcontainers import SortedList

class Solution1488_AvoidFloodInTheCity_Approach3:
    def avoidFlood(self, rains: List[int]) -> List[int]:
        res, full, dry = [-1]*len(rains), {}, SortedList()
        for i, lake in enumerate(rains):
            if lake == 0:
                dry.add(i)
                res[i] = 1
            elif lake in full:
                j = dry.bisect_right(full[lake])
                if j == len(dry):
                    return []
                res[dry[j]] = lake
                dry.pop(j)
                full[lake] = i
            else:
                full[lake] = i
        return res
