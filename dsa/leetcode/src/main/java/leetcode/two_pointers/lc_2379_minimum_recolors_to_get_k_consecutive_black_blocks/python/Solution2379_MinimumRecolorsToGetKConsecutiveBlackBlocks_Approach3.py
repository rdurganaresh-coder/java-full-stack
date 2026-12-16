# Problem: Minimum Recolors to Get K Consecutive Black Blocks
# Approach: Sliding window with fixed len||beats 100%
# Source: https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        n=len(blocks)
        recolor=W=blocks[:k].count('W')
        for l in range(n-k):
            W+=(blocks[l+k]=='W')-(blocks[l]=='W')
            recolor=min(recolor, W)
        return recolor
