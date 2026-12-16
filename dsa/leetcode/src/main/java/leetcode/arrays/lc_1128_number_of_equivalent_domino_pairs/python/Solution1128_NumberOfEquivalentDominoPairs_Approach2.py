# Problem: Number of Equivalent Domino Pairs
# Approach: ☢️📌✅ CANTOR PAIRING 🧩⭕HASHING⚡ || DEEP INSIGHT💸 n EXPLANATION 💟|| BEATS 💯【C++/Py3/Java/JS】
# Source: https://leetcode.com/problems/number-of-equivalent-domino-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1128_NumberOfEquivalentDominoPairs_Approach2:
    def cantor_pair(self, a: int, b: int) -> int:
        x, y = min(a, b), max(a, b)
        sum_xy = x + y
        return (sum_xy * (sum_xy + 1)) // 2 + y

    def numEquivDominoPairs(self, dominoes: List[List[int]]) -> int:
        count = 0
        freq = {}
        for a, b in dominoes:
            pair_value = self.cantor_pair(a, b)
            count += freq.get(pair_value, 0)
            freq[pair_value] = freq.get(pair_value, 0) + 1
        return count
