# Problem: Path Existence Queries in a Graph I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/path-existence-queries-in-a-graph-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3532_PathExistenceQueriesInAGraphI_Approach1:
    def pathExistenceQueries(
        self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]
    ) -> List[bool]:
        rights = [i - 1 for i in range(1, n) if nums[i] - nums[i - 1] > maxDiff]
        rights.append(n - 1)
        return [
            bisect_left(rights, x) == bisect_left(rights, y) for x, y in queries
        ]
