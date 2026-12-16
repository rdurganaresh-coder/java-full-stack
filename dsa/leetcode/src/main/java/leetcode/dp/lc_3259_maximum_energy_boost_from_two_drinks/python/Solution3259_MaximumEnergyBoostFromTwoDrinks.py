# Problem: Maximum Energy Boost From Two Drinks
# Approach: DP || O(1) space
# Source: https://leetcode.com/problems/maximum-energy-boost-from-two-drinks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3259_MaximumEnergyBoostFromTwoDrinks:
    def __init__(self):
        self.dp = []

    def f(self, A: List[int], B: List[int], i: int, curr: int) -> int:
        if i >= len(A):
            return 0
        if self.dp[i][curr] != -1:
            return self.dp[i][curr]

        ans = 0
        if curr == 1:
            ans = max(A[i] + self.f(A, B, i + 1, curr), self.f(A, B, i + 1, 1 - curr))
        else:
            ans = max(B[i] + self.f(A, B, i + 1, curr), self.f(A, B, i + 1, 1 - curr))

        self.dp[i][curr] = ans
        return ans

    def maxEnergyBoost(self, energyDrinkA: List[int], energyDrinkB: List[int]) -> int:
        n = len(energyDrinkA)
        self.dp = [[-1] * 2 for _ in range(n)]
        return max(self.f(energyDrinkA, energyDrinkB, 0, 1), self.f(energyDrinkA, energyDrinkB, 0, 0))
