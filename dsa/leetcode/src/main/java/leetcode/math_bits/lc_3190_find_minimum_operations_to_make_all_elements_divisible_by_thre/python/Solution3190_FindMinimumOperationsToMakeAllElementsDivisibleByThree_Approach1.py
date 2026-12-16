# Problem: Find Minimum Operations to Make All Elements Divisible by Three
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1:
    def minimumOperations(self, nums: List[int]) -> int:
        return sum(min(x % 3, 3 - x % 3) for x in nums)
