# Problem: Calculate Score After Performing Instructions
# Approach:  Python3 || simulation || T/S: 98% / 80%
# Source: https://leetcode.com/problems/calculate-score-after-performing-instructions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3522_CalculateScoreAfterPerformingInstructions_Approach2:
    def calculateScore(self, instructions: List[str], values: List[int]) -> int:

        n, idx, val = len(values), 0, 0

        while 0 <= idx < n and instructions[idx]:
            instr, instructions[idx] = instructions[idx], None

            if instr == 'add':
                val+= values[idx]
                idx+= 1

            else:
                idx+= values[idx]

        return val
