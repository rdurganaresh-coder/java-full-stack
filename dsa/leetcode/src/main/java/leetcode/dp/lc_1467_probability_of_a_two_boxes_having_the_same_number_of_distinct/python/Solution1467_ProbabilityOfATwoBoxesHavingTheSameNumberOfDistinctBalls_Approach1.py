# Problem: Probability of a Two Boxes Having The Same Number of Distinct Balls
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1:
    def getProbability(self, balls: list[int]) -> float:
        n = len(balls)
        total = sum(balls)
        half = total // 2
        ways = comb(total, half)
        good = 0
        def dfs(i, taken, d1, d2, ways):
            nonlocal good
            if i == n:
                if taken == half and d1 == d2:
                    good += ways
                return
            for ball in range(balls[i] + 1):
                nt = taken + ball
                if nt > half:
                    break
                w = ways * comb(balls[i], ball)
                dfs(i+1, nt, d1 + (ball > 0), d2 + (balls[i]-ball > 0), w)
        dfs(0, 0, 0, 0, 1)
        return good/ways
