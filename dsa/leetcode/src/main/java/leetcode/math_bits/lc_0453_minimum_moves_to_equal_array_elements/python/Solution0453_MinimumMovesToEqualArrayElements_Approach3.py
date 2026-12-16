# Problem: Minimum Moves to Equal Array Elements
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0453_MinimumMovesToEqualArrayElements_Approach3:
    def minMoves(self, nums: list[int]) -> int:
        mn = min(nums)
        return sum(x - mn for x in nums)
