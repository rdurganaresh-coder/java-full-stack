# Problem: Maximum White Tiles Covered by a Carpet
# Approach: Easy Python Solution
# Source: https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_left

class Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2:
    def maximumWhiteTiles(self, tiles: list[list[int]], carpetLen: int) -> int:
        N = len(tiles)
        tiles.sort()

        prefix = [(r-l)+1 for l, r in tiles]
        for i in range(1, N):
            prefix[i] += prefix[i-1]

        tiles_end = [i[1] for i in tiles]

        def _covered_count(index, start):
            left, right = 0, N-1
            end = start + carpetLen
            insertion_point = bisect_left(tiles_end, end, 0, N)
            sumi = 0
            if insertion_point > 0:
                sumi += prefix[insertion_point-1] - (prefix[index-1] if index > 0 else 0)
            if insertion_point < N:
                sumi += max(0, end-tiles[insertion_point][0])
            return sumi

        answer = 0

        for index in range(N):
            answer = max(answer, _covered_count(index, tiles[index][0]))
        return answer
