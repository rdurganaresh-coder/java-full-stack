# Problem: Sum of Even Numbers After Queries
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sum-of-even-numbers-after-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0985_SumOfEvenNumbersAfterQueries_Approach1(object):
    def sumEvenAfterQueries(self, A, queries):
        S = sum(x for x in A if x % 2 == 0)
        ans = []

        for x, k in queries:
            if A[k] % 2 == 0: S -= A[k]
            A[k] += x
            if A[k] % 2 == 0: S += A[k]
            ans.append(S)

        return ans
