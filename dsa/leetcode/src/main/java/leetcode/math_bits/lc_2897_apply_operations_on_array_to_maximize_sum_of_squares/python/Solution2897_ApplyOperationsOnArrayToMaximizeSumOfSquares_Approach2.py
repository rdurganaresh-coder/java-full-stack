# Problem: Apply Operations on Array to Maximize Sum of Squares
# Approach: ✅ Bits Are Coins, Stack Them Up Explained | O(n + k) | 2 Lines
# Source: https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2:
    def maxSum(self, nums: list[int], k: int) -> int:
        cnt = [sum(x >> b & 1 for x in nums) for b in range(30)]  # coins in each bit column, never changes
        total = 0
        for i in range(k):  # build row i of the stacked picture
            row = sum(1 << b for b in range(30) if cnt[b] > i)  # a coin from every column with more than i coins
            total += row * row
        return total % (10**9 + 7)
