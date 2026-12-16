# Problem: Divide Array Into Equal Pairs
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/divide-array-into-equal-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2206_DivideArrayIntoEqualPairs_Approach2:
    def divideArray(self, nums: List[int]) -> bool:
        # Count frequency of each number using Counter
        frequency = Counter(nums)

        # Check if each number appears even number of times
        return all(count % 2 == 0 for count in frequency.values())
