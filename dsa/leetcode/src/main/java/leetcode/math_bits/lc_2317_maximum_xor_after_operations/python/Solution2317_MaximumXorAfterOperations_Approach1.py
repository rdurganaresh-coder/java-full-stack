# Problem: Maximum XOR After Operations
# Approach: Python. few lines code but a bit more explanation provided.
# Source: https://leetcode.com/problems/maximum-xor-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2317_MaximumXorAfterOperations_Approach1:
    def maximumXOR(self, nums: List[int]) -> int:
        r = 0
        for n in nums:
            r|=n

        return r
