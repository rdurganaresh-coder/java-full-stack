# Problem: Find Minimum Operations to Make All Elements Divisible by Three
# Approach: 1-liner|beats 100%
# Source: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2:
    def minimumOperations(self, nums: List[int]) -> int:
        return sum(x%3!=0 for x in nums)
