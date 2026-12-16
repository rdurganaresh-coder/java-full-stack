# Problem: Number of Common Factors
# Approach: Number of Common Factors
# Source: https://leetcode.com/problems/number-of-common-factors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2427_NumberOfCommonFactors_Approach2:
    def commonFactors(self, a: int, b: int) -> int:
        m = min(a,b)
        c = 0
        for i in range(1,m+1):
            if a%i==0 and b%i==0:
                c+=1
        return c
