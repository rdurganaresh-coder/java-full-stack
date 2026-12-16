# Problem: Separate Black and White Balls
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/separate-black-and-white-balls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2938_SeparateBlackAndWhiteBalls_Approach2:
    def minimumSteps(self, s: str) -> int:
        total_swaps = 0
        black_ball_count = 0

        # Iterate through each ball in the string
        for char in s:
            if char == "0":
                total_swaps += black_ball_count
            else:
                black_ball_count += 1

        return total_swaps
