# Problem: Count Pairs That Form a Complete Day I
# Approach: Count Pairs That Form a Complete Day I.
# Source: https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3184_CountPairsThatFormACompleteDayI_Approach1:
    def countCompleteDayPairs(self, hours):

        ctr = Counter(map(lambda x: x %24, hours))

        count = sum(ctr[i] * ctr[24-i]
                                   for i in range(1, 12))

        return count + (ctr[12] * (ctr[12] - 1) + 
                                ctr[0] * (ctr[0] - 1))//2
