# Problem: Number of Equivalent Domino Pairs
# Approach: 🎯 Count Equivalent Domino Pairs — Efficient Pair Grouping!
# Source: https://leetcode.com/problems/number-of-equivalent-domino-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1128_NumberOfEquivalentDominoPairs_Approach3:
    def numEquivDominoPairs(self, dominoes):
        from collections import defaultdict
        count_map = defaultdict(int)
        count = 0
        for a, b in dominoes:
            key = tuple(sorted((a, b)))
            count_map[key] += 1
        for freq in count_map.values():
            count += freq * (freq - 1) // 2
        return count
