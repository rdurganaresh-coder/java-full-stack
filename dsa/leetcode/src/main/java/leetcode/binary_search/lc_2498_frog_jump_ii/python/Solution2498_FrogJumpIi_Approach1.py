# Problem: Frog Jump II
# Approach: Trust Me Intuition Finally Clicks (Greedy Skip-One)
# Source: https://leetcode.com/problems/frog-jump-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2498_FrogJumpIi_Approach1:
    def maxJump(self, stones: List[int]) -> int:
        # Base: first jump from stone 0 to stone 1 can be part of answer.
        ans = stones[1] - stones[0]

        # Core greedy check: jump over exactly one stone each time.
        # This captures both forward and return alternating paths.
        for i in range(2, len(stones)):
            ans = max(ans, stones[i] - stones[i - 2])

        return ans
