# Problem: Transform Array to All Equal Elements
# Approach: 🙂 Hashmap
# Source: https://leetcode.com/problems/transform-array-to-all-equal-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3576_TransformArrayToAllEqualElements_Approach3:
    def canMakeEqual(self, nums: List[int], k: int) -> bool:
        N = len(nums)
        valToCount = Counter(nums)

        # Try to make all values in nums equal to val
        def canWeMakeAllVal(val):
            if val in valToCount:
                if valToCount[val] == N:
                    # Edge case: all values are equal already
                    return True

                if (valToCount[val] % 2 == 0):
                    # Must have even # of val to do the following.
                    # Find the distance between all (val, val) pairs (once for each new val we see)
                    transforms = 0
                    dist = 0
                    pending = False # Has a pending val that we need to pair up with
                    for num in nums:
                        if num == val:
                            if not pending:
                                pending = True
                            else:
                                # Found the other val to make a pair
                                transforms += dist
                                dist = 0
                                pending = False

                        if pending:
                            dist += 1

                    if transforms <= k:
                        return True

        # Try to make all values -1
        if canWeMakeAllVal(-1): return True
        # Try to make all values 1
        if canWeMakeAllVal(1): return True

        return False
