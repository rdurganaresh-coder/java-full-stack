# Problem: Smallest Rotation with Highest Score
# Approach: Smallest Rotation with Highest Score-Difference Array & Prefix Sum Optimization for Rotation Scoring
# Source: https://leetcode.com/problems/smallest-rotation-with-highest-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0798_SmallestRotationWithHighestScore_Approach2:
    def bestRotation(self, nums: List[int]) -> int:
        n = len(nums)
        change = [0] * n

        score = 0

        for i, val in enumerate(nums):
            if val <= i:
                score += 1

            low = (i + 1) % n
            high = (i - val + 1) % n

            change[low] += 1
            change[high] -= 1

            if low >= high:
                change[0] += 1

        max_score = score
        best_k = 0

        for k in range(1, n):
            score += change[k]
            if score > max_score:
                max_score = score
                best_k = k

        return best_k
