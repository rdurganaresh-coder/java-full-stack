# Problem: Maximum Number of Groups Entering a Competition
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-groups-entering-a-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2:
    def maximumGroups(self, grades: list[int]) -> int:
        grades.sort()
        groups, prev, curr, cnt = 0, 0, 0, 0
        for grade in grades:
            curr += grade
            cnt += 1
            if cnt > groups and curr > prev:
                groups += 1
                prev = curr
                curr = 0
                cnt = 0
        return groups
