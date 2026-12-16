# Problem: Minimum Number of Operations to Make Arrays Similar
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-arrays-similar/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach1:
    def makeSimilar(self, nums: list[int], target: list[int]) -> int:
        numsEven = sorted(x for x in nums if x % 2 == 0)
        targEven = sorted(x for x in target if x % 2 == 0)
        numsOdd = sorted(x for x in nums if x % 2)
        targOdd = sorted(x for x in target if x % 2)
        cnt = 0
        for n, t in zip(numsEven, targEven):
            if n > t:
                cnt += n - t
        for n, t in zip(numsOdd, targOdd):
            if n > t:
                cnt += n - t
        return cnt // 2
