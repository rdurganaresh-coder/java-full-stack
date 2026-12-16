# Problem: Apply Operations on Array to Maximize Sum of Squares
# Approach: God is Great 491
# Source: https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3:
     def maxSum(self, A: List[int], k: int) -> int:
        count = [0] * 35
        for a in A:
            for i in range(35):
                if a & (1 << i):
                    count[i] += 1
        res = 0
        mod = 10 ** 9 + 7
        for j in range(k):
            cur = 0
            for i in range(35):
                if count[i]:
                    count[i] -= 1
                    cur += 1 << i
            res += cur * cur % mod
        return res % mod
