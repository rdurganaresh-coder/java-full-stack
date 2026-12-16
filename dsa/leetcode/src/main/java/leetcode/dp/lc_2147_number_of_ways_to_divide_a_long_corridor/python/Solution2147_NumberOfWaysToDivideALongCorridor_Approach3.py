# Problem: Number of Ways to Divide a Long Corridor
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2147_NumberOfWaysToDivideALongCorridor_Approach3:
    def numberOfWays(self, corridor: str) -> int:
        # Store 1000000007 in a variable for convenience
        MOD = 1_000_000_007

        # Initial values of three variables
        zero = 0
        one = 0
        two = 1

        # Compute using derived equations
        for thing in corridor:
            if thing == "S":
                zero = one
                one, two = two, one
            else:
                two = (two + zero) % MOD

        # Return the result
        return zero
