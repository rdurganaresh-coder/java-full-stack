# Problem: Baseball Game
# Approach: Python O(N) time and space complexity, Baseball game. 
# Source: https://leetcode.com/problems/baseball-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0682_BaseballGame_Approach2:
    def calPoints(self, operations: List[str]) -> int:
        res = []
        for i in range(len(operations)):
            try:
                res.append(int(operations[i]))
            except ValueError:
                if operations[i] == "+":
                    res.append(res[-2] + res[-1])
                elif operations[i] == "D":
                    res.append(res[-1] * 2)
                elif operations[i] == "C":
                    res.pop()  # pop is way quicker here than del
        return sum(res)
