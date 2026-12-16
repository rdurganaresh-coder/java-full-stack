# Problem: Number of Ways to Reorder Array to Get Same BST
# Approach: ✅ Shuffle Two Piles | Walls + Monotonic Stack | O(n) Explained | Beats 100%
# Source: https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2:
    def numOfWays(self, nums: List[int]) -> int:
        n = len(nums)
        born = [-1] * (n + 2)  # insertion time of each value; the walls 0 and n + 1 come before everything
        for t, x in enumerate(nums):
            born[x] = t

        sizes, stack = 1, [0]  # product of subtree sizes; values with increasing insertion times
        for v in range(1, n + 2):
            while born[stack[-1]] > born[v]:  # v is the right wall of the value on top
                stack.pop()
                sizes *= v - stack[-1] - 1  # and the value below it is the left wall
            stack.append(v)

        return (factorial(n) // sizes - 1) % (10**9 + 7)
