# Problem: Minimum Moves to Equal Array Elements
# Approach: God is Great 511
# Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0453_MinimumMovesToEqualArrayElements_Approach2:
    def minMoves(self, nums):
        min_element = min(nums)
        return sum(num - min_element for num in nums)
