# Problem: Path Existence Queries in a Graph I
# Approach: No Graph ❌| No DSU ❌| simple thought process✅ 
# Source: https://leetcode.com/problems/path-existence-queries-in-a-graph-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3532_PathExistenceQueriesInAGraphI_Approach3(object):
    def pathExistenceQueries(self, n, nums, maxDiff, queries):
        """
        :type n: int
        :type nums: List[int]
        :type maxDiff: int
        :type queries: List[List[int]]
        :rtype: List[bool]
        """
        group = [0] * n
        currentGroup = 0

        for i in range(1, n):
            if nums[i] - nums[i - 1] > maxDiff:
                currentGroup += 1
            group[i] = currentGroup

        res = []
        for u, v in queries:
            res.append(group[u] == group[v])

        return res
