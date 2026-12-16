# Problem: Assign Elements to Groups with Constraints
# Approach: python, beat 100%, O(nlogn)
# Source: https://leetcode.com/problems/assign-elements-to-groups-with-constraints/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3447_AssignElementsToGroupsWithConstraints_Approach1:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:
        # each number => smallest index
        mp = {}
        max_num = max(groups)
        for i, e in enumerate(elements):
            num = e
            # 优化
            if e not in mp:
                while e <= max_num:
                    if e not in mp:
                        mp[e] = i
                    e += num

        res = []
        for e in groups:
            if e not in mp:
                res.append(-1)
            else:
                res.append(mp[e])

        return res
