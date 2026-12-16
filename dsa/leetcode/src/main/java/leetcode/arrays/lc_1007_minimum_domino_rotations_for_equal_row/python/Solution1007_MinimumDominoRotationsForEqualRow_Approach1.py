# Problem: Minimum Domino Rotations For Equal Row
# Approach: [Java/Python 3] one pass counting, O(A + B) w/ brief explanation and analysis.
# Source: https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution1007_MinimumDominoRotationsForEqualRow_Approach1:
    def minDominoRotations(self, A: List[int], B: List[int]) -> int:
        if len(A) != len(B): return -1
        same, countA, countB = Counter(), Counter(A), Counter(B)
        for a, b in zip(A, B):
            if a == b:
                same[a] += 1
        for i in range(1, 7):
            if countA[i] + countB[i] - same[i] == len(A):
                return min(countA[i], countB[i]) - same[i]        
        return -1
