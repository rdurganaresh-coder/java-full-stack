# Problem: Assign Elements to Groups with Constraints
# Approach: Python3 || 7 lines,   map    || T/S: 88% / 34%
# Source: https://leetcode.com/problems/assign-elements-to-groups-with-constraints/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3447_AssignElementsToGroupsWithConstraints_Approach2:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:

        d, mx = defaultdict(lambda: -1), max(groups)+1

        for i, element in enumerate(elements):
            if element in d: continue

            for num in range(element, mx, element):
                if num in d: continue
                d[num] = i

        return list(map(lambda x: d[x], groups))
