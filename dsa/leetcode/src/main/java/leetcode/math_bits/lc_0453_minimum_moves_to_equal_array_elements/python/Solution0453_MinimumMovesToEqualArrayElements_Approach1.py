# Problem: Minimum Moves to Equal Array Elements
# Approach: ✅ Don’t Simulate, Solve min · n = sum | Closed Form | Beats 100%
# Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0453_MinimumMovesToEqualArrayElements_Approach1:
    def minMoves(self, nums: List[int]) -> int:
        return sum(nums) - len(nums) * min(nums)
