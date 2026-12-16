# Problem: Kth Smallest Amount With Single Denomination Combination
# Approach: Principle of Inclusion-Exclusion | Binary Search | Subsets || Gosper's Hack
# Source: https://leetcode.com/problems/kth-smallest-amount-with-single-denomination-combination/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3:
    def findKthSmallest(self, coins: List[int], k: int) -> int:    
        def check(m):
            tot = 0
            for x in range(1, len(coins) + 1):
                for c in combinations(coins, x):
                    tot += m // lcm(*c) * pow(-1, x + 1)
            return tot >= k

        return bisect_left(range(k * coins[0] + 1), True, lo=1, key=check)
