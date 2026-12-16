# Problem: Number of Ways to Reach a Position After Exactly k Steps
# Approach: Python3 ||  3 lines, combs, w/ explanation  ||  T/S: 90% / 98%
# Source: https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach1:          
    def numberOfWays(self, startPos: int, endPos: int, k: int) -> int:

        dist = endPos-startPos

        if k%2 != dist%2 or abs(dist) > k: return 0

        return comb(k, (dist+k)//2) %1_000_000_007
