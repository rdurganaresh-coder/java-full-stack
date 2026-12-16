# Problem: Path Existence Queries in a Graph I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/path-existence-queries-in-a-graph-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3532_PathExistenceQueriesInAGraphI_Approach2:
    def pathExistenceQueries(
        self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]
    ) -> List[bool]:
        tags = [0] * n
        for i in range(1, n):
            tags[i] = tags[i - 1] + (
                1 if nums[i] - nums[i - 1] > maxDiff else 0
            )

        return [tags[x] == tags[y] for x, y in queries]
