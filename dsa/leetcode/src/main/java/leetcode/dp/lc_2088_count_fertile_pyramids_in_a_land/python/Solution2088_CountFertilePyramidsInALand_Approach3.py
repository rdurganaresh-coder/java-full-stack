# Problem: Count Fertile Pyramids in a Land
# Approach: ✅ A Pyramid Scheme That Works | DP | Bitmasks | Beats 100%
# Source: https://leetcode.com/problems/count-fertile-pyramids-in-a-land/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2088_CountFertilePyramidsInALand_Approach3:
    def countPyramids(self, grid: list[list[int]]) -> int:
        def count(G: list[list[int]]) -> int:
            ans, prv = 0, [0] * len(G[0])
            for row in G:
                cur = row[:]
                for c in range(1, len(row) - 1):
                    if row[c]:
                        above = min(prv[c - 1], prv[c], prv[c + 1])
                        cur[c] += above
                        ans += above
                prv = cur

            return ans

        return count(grid) + count(grid[::-1])
