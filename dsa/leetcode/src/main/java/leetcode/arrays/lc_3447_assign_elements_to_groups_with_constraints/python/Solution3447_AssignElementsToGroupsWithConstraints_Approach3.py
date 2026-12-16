# Problem: Assign Elements to Groups with Constraints
# Approach: Simple and clear solution using Sieve
# Source: https://leetcode.com/problems/assign-elements-to-groups-with-constraints/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3447_AssignElementsToGroupsWithConstraints_Approach3:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:
        n = len(groups)
        maxSize = max(groups)

        sieve = {}
        defaultIdx = -1

        for i, e in enumerate(elements):
            if e == 1:
                defaultIdx = i
                break

            if e in sieve:
                continue

            for val in range(e, maxSize + 1, e):
                if val not in sieve:
                    sieve[val] = i

        result = []        
        for i in range(n):
            chosenIdx = sieve.get(groups[i], defaultIdx)
            result.append(chosenIdx)

        return result
