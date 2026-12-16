# Problem: Minimum Moves to Equal Array Elements II
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2:
    def minMoves2(self, nums: list[int]) -> int:
        nums.sort()
        median = nums[len(nums) // 2]
        moves = 0
        for num in nums:
            moves += abs(num - median)
        return moves
