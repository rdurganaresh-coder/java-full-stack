# Problem: Minimum White Tiles After Covering With Carpets
# Approach: Simple DP || Dont waste time on prefix sum the topic tag is a waste || wasted 2hrs then got sol
# Source: https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach2:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:
        '''
        so we can do is check if place the carpet at any index can we reduce the number of white tiles here
        so check if at all tiles if we not place carpet and tiles is white then it will increase total tiles
        else skip the tiles till carpet len so what we do is we just calculate if we place or not place a carpet at a particular index
        '''
        n = len(floor)
        @lru_cache(None)
        def helper(idx,carpet):
            if idx >= n:
                return 0
            ans = float("inf")
            ans = min(ans,(floor[idx] == '1')+helper(idx+1,carpet))
            if carpet:
                ans = min(ans,helper(idx+carpetLen,carpet-1))
            return ans
        return helper(0,numCarpets)
