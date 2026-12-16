# Problem: Cycle Length Queries in a Tree
# Approach: Cycle Length Queries in a Tree (2509Q)
# Source: https://leetcode.com/problems/cycle-length-queries-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution2509_CycleLengthQueriesInATree_Approach2:
    def cycleLengthQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        ans = []
        for a, b in queries:
            t = 1  # start with the extra edge
            while a != b:
                if a > b:
                    a //= 2
                else:
                    b //= 2
                t += 1
            ans.append(t)
        return ans
