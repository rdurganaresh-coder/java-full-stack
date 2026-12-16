# Problem: Maximum Matching of Players With Trainers
# Approach: (Radix) sort +2 pointers vs binary search|C++8ms|Py3|C 100%
# Source: https://leetcode.com/problems/maximum-matching-of-players-with-trainers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2:
    def matchPlayersAndTrainers(self, p: List[int], t: List[int]) -> int:
        p.sort()
        t.sort()
        m, match, j=len(t), 0, 0
        for i, pi in enumerate(p):
            while j<m and t[j]<pi: j+=1
            if j<m:
                j+=1
                match+=1
        return match
