# Problem: Count Number of Ways to Place Houses
# Approach: DP Explained
# Source: https://leetcode.com/problems/count-number-of-ways-to-place-houses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2320_CountNumberOfWaysToPlaceHouses_Approach2:
    def countHousePlacements(self, n: int) -> int:
        mod = 10 ** 9 + 7
        # house[i] = Number of valid arrangements for positions 1 to i, where position i has a house
        # space[i] = Number of valid arrangements for positions 1 to i, where position i is empty
        house = [0] * n
        space = [0] * n
        # for n = 1, only one arrangement with house and one arrangement with space
        house[0] = 1
        space[0] = 1
        total = 2
        for i in range(1, n):
            # space[i - 1] means previous space is empty which is required for current house
            house[i] = space[i - 1]
            # previous house/space does not matter for space
            space[i] = total
            total = (space[i] + house[i]) % mod

        return pow(total, 2, mod)
