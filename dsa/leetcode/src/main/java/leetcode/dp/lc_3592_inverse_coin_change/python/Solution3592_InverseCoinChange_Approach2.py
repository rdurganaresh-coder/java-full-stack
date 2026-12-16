# Problem: Inverse Coin Change
# Approach: Python3 ||  nested loops || T/S: 99% / 87%
# Source: https://leetcode.com/problems/inverse-coin-change/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3592_InverseCoinChange_Approach2:
    def findCoins(self, numWays: List[int]) -> List[int]:

        numWays = [1] + numWays
        n, res = len(numWays), []

        for left in range(1, n):
            if numWays[left] > 1: return []
            if numWays[left] == 0: continue

            res.append(left)
            rght = n - 1

            while rght >= left:
                numWays[rght] -= numWays[rght - left]
                if numWays[rght] < 0:   return []
                rght -= 1

        return res
