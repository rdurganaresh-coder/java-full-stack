# Problem: Maximize the Minimum Game Score
# Approach: Easy Python Solution || Simple Explanation Given ||
# Source: https://leetcode.com/problems/maximize-the-minimum-game-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3449_MaximizeTheMinimumGameScore_Approach3:
    def maxScore(self, points: List[int], m: int) -> int:
        n = len(points)
        pts = points  # local alias to reduce attribute lookup overhead
        if m < n:
            return 0

        def possible(count, moves):
            score = pts[0]
            moves -= 1  # first move used to get to index 0
            # Iterate over each index
            for i in range(n):
                nextScore = 0
                # If current score is too low, perform extra oscillations.
                if score < count:
                    diff = count - score
                    # Replace math.ceil(diff / pts[i]) with integer math.
                    required_moves = (diff + pts[i] - 1) // pts[i]
                    if moves < 2 * required_moves:
                        return False
                    moves -= 2 * required_moves
                    if i + 1 < n:
                        nextScore += pts[i + 1] * required_moves
                if i + 1 < n:
                    # If no moves remain and nextScore is too low, fail early.
                    if moves <= 0 and nextScore < count:
                        return False
                    moves -= 1  # cost for moving forward
                    nextScore += pts[i + 1]
                score = nextScore
            return True

        low, high = 0, min(pts) * m
        while low < high:
            mid = (low + high + 1) // 2
            if possible(mid, m):
                low = mid
            else:
                high = mid - 1
        return low
