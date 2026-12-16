# Problem: Greatest Sum Divisible by Three
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/greatest-sum-divisible-by-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1262_GreatestSumDivisibleByThree_Approach3:
    def maxSumDivThree(self, nums: List[int]) -> int:
        f = [0, -float("inf"), -float("inf")]
        for num in nums:
            g = f[:]
            for i in range(3):
                g[(i + num % 3) % 3] = max(g[(i + num % 3) % 3], f[i] + num)
            f = g
        return f[0]
