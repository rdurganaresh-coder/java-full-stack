# Problem: Find the Largest Almost Missing Integer
# Approach: Max Almost Missing Integer | ​Greedy | 3 Cases Explained | Beats 100%
# Source: https://leetcode.com/problems/find-the-largest-almost-missing-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3471_FindTheLargestAlmostMissingInteger_Approach2:

    def largestInteger(self, A: List[int], k: int) -> int:

        f = [0] * 51

        for x in A:

            f[x] += 1


        res, n = -1, len(A)

        for i, c in enumerate(A):

            if k == n or (f[c]==1 and (k==1 or not i or i+1==n)):

                res = max(res, c)


        return res
