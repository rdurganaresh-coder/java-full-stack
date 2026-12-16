# Problem: Pairs of Songs With Total Durations Divisible by 60
# Approach: 1 ms Beats 97.68% || with INDIAN tAdka || [CPP/JAVA/PY]  --code || Pure Intution
# Source: https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60:
    def numPairsDivisibleBy60(self, time: List[int]) -> int:
        remainders = [0] * 60
        for t in time:
            remainders[t % 60] += 1

        count = 0

        # Case 1: Songs with remainder 0
        count += remainders[0] * (remainders[0] - 1) // 2

        # Case 2: Songs with remainder 30
        count += remainders[30] * (remainders[30] - 1) // 2

        # Case 3: Complementary pairs (i and 60 - i)
        for i in range(1, 30):
            count += remainders[i] * remainders[60 - i]

        return count
