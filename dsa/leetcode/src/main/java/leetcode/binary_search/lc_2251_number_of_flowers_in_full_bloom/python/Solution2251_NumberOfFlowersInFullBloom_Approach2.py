# Problem: Number of Flowers in Full Bloom
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/number-of-flowers-in-full-bloom/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from sortedcontainers import SortedDict

class Solution2251_NumberOfFlowersInFullBloom_Approach2:
    def fullBloomFlowers(self, flowers: List[List[int]], people: List[int]) -> List[int]:
        difference = SortedDict({0: 0})
        for start, end in flowers:
            difference[start] = difference.get(start, 0) + 1
            difference[end + 1] = difference.get(end + 1, 0) - 1

        positions = []
        prefix = []
        curr = 0
        for key, val in difference.items():
            positions.append(key)
            curr += val
            prefix.append(curr)

        ans = []
        for person in people:
            i = bisect_right(positions, person) - 1
            ans.append(prefix[i])

        return ans
