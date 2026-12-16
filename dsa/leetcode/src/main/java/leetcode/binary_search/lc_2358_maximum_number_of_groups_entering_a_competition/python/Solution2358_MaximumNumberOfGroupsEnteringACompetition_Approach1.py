# Problem: Maximum Number of Groups Entering a Competition
# Approach:  GREEDY ||20 ms Beats 26.98% || with INDIAN tAdka || [cpp/java/py] --code
# Source: https://leetcode.com/problems/maximum-number-of-groups-entering-a-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach1:
    def maximumGroups(self, grades: List[int]) -> int:
        n = len(grades)
        grades.sort()

        groups, size, used = 0, 1, 0
        while used + size <= n:
            used += size
            groups += 1
            size += 1
        return groups
