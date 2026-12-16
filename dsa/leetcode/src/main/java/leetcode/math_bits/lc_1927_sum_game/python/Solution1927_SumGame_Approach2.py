# Problem: Sum Game
# Approach: Optimal Strategy | Math Induction | Game Theory Explained
# Source: https://leetcode.com/problems/sum-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1927_SumGame_Approach2:
    def sumGame(self, num: str) -> bool:
        n = len(num)
        sumL = sumR = qL = qR = 0

        for i in range(n):
            if i < n // 2:
                if num[i] == '?':
                    qL += 1
                else:
                    sumL += int(num[i])
            else:
                if num[i] == '?':
                    qR += 1
                else:
                    sumR += int(num[i])

        # Case 1: string only contains digits
        if qL + qR == 0:
            return sumL != sumR

        # Case 2: odd no. of '?'
        if (qL + qR) % 2:
            return True

        # Case 3: even no. of '?'
        # 3a:
        if qL == qR:
            return sumL != sumR

        # 3b: 
        return 2 * (sumL - sumR) != 9 * (qR - qL)
