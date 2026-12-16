# Problem: Triples with Bitwise AND Equal To Zero
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution0982_TriplesWithBitwiseAndEqualToZero_Approach3:
    def countTriplets(self, nums: list[int]) -> int:
        counts = Counter()
        for a in nums:
            for b in nums:
                counts[a & b] += 1
        res = 0
        for x in nums:
            for k, v in counts.items():
                if x & k == 0:
                    res += v
        return res
