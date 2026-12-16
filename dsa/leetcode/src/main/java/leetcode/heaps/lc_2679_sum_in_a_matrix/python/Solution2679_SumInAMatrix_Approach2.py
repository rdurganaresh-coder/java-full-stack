# Problem: Sum in a Matrix
# Approach: I HOPE THIS SOLUTION HELPS YOU || BEATS 98 % || ✌️🧛|| 2 LINES CODE
# Source: https://leetcode.com/problems/sum-in-a-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2679_SumInAMatrix_Approach2:
    def matrixSum(self, nums: List[List[int]]) -> int:
        new = [sorted(i) for i in nums]
        return sum([max(i) for i in zip(*new)])
