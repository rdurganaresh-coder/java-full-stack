# Problem: Calculate Score After Performing Instructions
# Approach: Easy to understand solution with explanation✅✅🔥
# Source: https://leetcode.com/problems/calculate-score-after-performing-instructions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3522_CalculateScoreAfterPerformingInstructions_Approach3:
    def calculateScore(self, instructions: List[str], values: List[int]) -> int:
        n = len(instructions)
        visited = [False] * n
        score = 0
        i = 0

        while 0 <= i < n and not visited[i]:
            visited[i] = True

            if instructions[i] == "jump":
                i += values[i]
            else:
                score += values[i]
                i += 1

        return score
