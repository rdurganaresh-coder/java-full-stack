# Problem: Calculate Score After Performing Instructions
# Approach: 📌✅🥽BEATS💯⚡【C++/Java/Py3/JS】🚀 EASY n CLEAN EXPLANATION⭕💌
# Source: https://leetcode.com/problems/calculate-score-after-performing-instructions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3522_CalculateScoreAfterPerformingInstructions_Approach1:
    def calculateScore(self, instructions: list[str], values: list[int]) -> int:
        score = 0
        indices = [False] * len(values)
        i = 0
        while 0 <= i < len(values) and not indices[i]:
            indices[i] = True
            score += values[i] if instructions[i] == "add" else 0
            i += 1 if instructions[i] == "add" else values[i]
        return score
