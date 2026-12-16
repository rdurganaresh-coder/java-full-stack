# Problem: Smallest Missing Integer Greater Than Sequential Prefix Sum
# Approach: Using Hash Set → Boolean Array | Optimal Solution | Beats 100%
# Source: https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3:
    def missingInteger(self, A: list[int]) -> int:
        n = len(A)
        seen = set(A)
        sum = A[0]

        for i in range(1, n):
            if A[i] == A[i - 1] + 1:
                sum += A[i]
            else:
                break

        while sum in seen:
            sum += 1

        return sum
