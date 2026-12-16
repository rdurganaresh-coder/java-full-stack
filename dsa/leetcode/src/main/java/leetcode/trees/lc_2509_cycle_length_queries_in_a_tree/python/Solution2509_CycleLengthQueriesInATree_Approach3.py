# Problem: Cycle Length Queries in a Tree
# Approach: Python Solution
# Source: https://leetcode.com/problems/cycle-length-queries-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2509_CycleLengthQueriesInATree_Approach3:
    def cycleLengthQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        ans = []

        for a, b in queries:
            length = 1

            while a != b:
                if a > b:
                    a //= 2
                else:
                    b //= 2
                length += 1

            ans.append(length)

        return ans
