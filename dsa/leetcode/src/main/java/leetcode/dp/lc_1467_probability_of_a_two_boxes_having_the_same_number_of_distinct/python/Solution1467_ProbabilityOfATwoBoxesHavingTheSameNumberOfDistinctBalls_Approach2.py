# Problem: Probability of a Two Boxes Having The Same Number of Distinct Balls
# Approach: Pure Combinatorics + Cartesian Product | No Recursion, No DP
# Source: https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import comb

class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2:
    def getProbability(self, balls: list[int]) -> float:
        n = sum(balls) // 2
        ans = 0
        cart = [[]]

        for i in balls[:-1]:
            l = []
            for lst in cart:
                for j in range(i + 1):
                    l.append(lst + [j])
            cart = l

        for lst in cart:
            last = n - sum(lst)

            if 0 <= last <= balls[-1]:
                lst = lst + [last]
                f = 0
                s = 0
                ways = 1

                for i in range(len(balls)):
                    if lst[i] > 0:
                        f += 1
                    if lst[i] < balls[i]:
                        s += 1

                    ways *= comb(balls[i], lst[i])

                if f == s:
                    ans += ways

        return ans / comb(2 * n, n)
