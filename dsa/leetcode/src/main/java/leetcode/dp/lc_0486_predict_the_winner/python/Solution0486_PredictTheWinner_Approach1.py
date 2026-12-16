# Problem: Predict the Winner
# Approach: Full Explanation | Recursion | DFS | Memoization || Bottom-UP DP || Beats 100%
# Source: https://leetcode.com/problems/predict-the-winner/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0486_PredictTheWinner_Approach1:
    def predictTheWinner(self, A: List[int]) -> bool:
        n = len(A)
        if ~n & 1: return True

        @cache
        def maxDiff(i: int, j: int) -> int:
            if i == j: return A[i]
            return max(A[i] - maxDiff(i + 1, j),
                       A[j] - maxDiff(i, j - 1))

        return maxDiff(0, n - 1) >= 0
