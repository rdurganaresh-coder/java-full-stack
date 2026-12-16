# Problem: Maximize the Minimum Game Score
# Approach: Python - Binary search
# Source: https://leetcode.com/problems/maximize-the-minimum-game-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3449_MaximizeTheMinimumGameScore_Approach2:
    def maxScore(self, points: List[int], m: int) -> int:

        def possible(count, m):
            score = points[0]
            m -= 1
            # print(count)
            for i in range(len(points)):
                nextScore = 0
                if score < count:
                    diff = count - score
                    moves = math.ceil(diff / points[i])
                    if m - (2 * moves) < 0:
                        return False
                    m -= 2 * moves
                    if i + 1 < len(points):
                        nextScore += points[i + 1] * moves
                    # print(scores, count, m)

                if i + 1 < len(points):
                    if m <= 0 and nextScore < count:
                        return False
                    m -= 1
                    nextScore += points[i + 1]
                score = nextScore
            return True


        if m < len(points):
            return 0
        low = 0
        high = min(points) * m
        # print(low, high)
        while low < high:
            middle = (low + high + 1) // 2
            if possible(middle, m):
                low = middle
            else:
                high = middle - 1
        return low
