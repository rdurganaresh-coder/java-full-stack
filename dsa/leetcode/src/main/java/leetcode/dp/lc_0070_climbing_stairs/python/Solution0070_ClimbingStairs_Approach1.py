# Problem: Climbing Stairs
# Approach: 【Video】Dynamic Programming Solution
# Source: https://leetcode.com/problems/climbing-stairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0070_ClimbingStairs_Approach1:
    def climbStairs(self, n: int) -> int:
        if n <= 3: return n

        prev1 = 3
        prev2 = 2
        cur = 0

        for _ in range(3, n):
            cur = prev1 + prev2
            prev2 = prev1
            prev1 = cur

        return cur
