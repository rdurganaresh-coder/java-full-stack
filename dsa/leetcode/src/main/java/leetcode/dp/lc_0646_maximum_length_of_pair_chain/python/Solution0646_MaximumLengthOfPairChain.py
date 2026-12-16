# Problem: Maximum Length of Pair Chain
# Approach: Video Solution
# Source: https://leetcode.com/problems/maximum-length-of-pair-chain/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0646_MaximumLengthOfPairChain:
    def findLongestChain(self, pairs: List[List[int]]) -> int:
        pairs.sort(key=lambda x: x[1])

        prev = pairs[0]
        res = 1

        for cur in pairs[1:]:
            if cur[0] > prev[1]:
                res += 1
                prev = cur

        return res
