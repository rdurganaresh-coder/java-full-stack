# Problem: Number of Equivalent Domino Pairs
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-equivalent-domino-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1128_NumberOfEquivalentDominoPairs_Approach1:
    def numEquivDominoPairs(self, dominoes: List[List[int]]) -> int:
        num = [0] * 100
        ret = 0
        for x, y in dominoes:
            val = x * 10 + y if x <= y else y * 10 + x
            ret += num[val]
            num[val] += 1
        return ret
