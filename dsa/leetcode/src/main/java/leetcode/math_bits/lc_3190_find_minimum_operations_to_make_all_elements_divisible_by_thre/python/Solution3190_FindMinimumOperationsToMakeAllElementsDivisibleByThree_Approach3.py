# Problem: Find Minimum Operations to Make All Elements Divisible by Three
# Approach: Python 3 || 1 line, x mod 3  || T/S: 98% / 81%
# Source: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach3:
    def minimumOperations(self, nums: List[int]) -> int:

        return sum(map(lambda x: bool(x %3), nums))
