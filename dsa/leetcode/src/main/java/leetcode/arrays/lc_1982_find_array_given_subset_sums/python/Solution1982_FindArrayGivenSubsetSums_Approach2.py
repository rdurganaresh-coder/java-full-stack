# Problem: Find Array Given Subset Sums
# Approach: Multiset Solution
# Source: https://leetcode.com/problems/find-array-given-subset-sums/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1982_FindArrayGivenSubsetSums_Approach2:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        # Sort the subset sums
        sums.sort()
        result = []

        # recover one element at a time
        for _ in range(n):
            # The smallest element is always 0 (empty subset)
            # The second smallest is the next element difference
            x = sums[1] - sums[0]

            # Counter to manage multiset
            count = Counter(sums)

            # Two groups:
            # group_without_x: subset sums NOT having x
            # group_with_x: subset sums having x
            group_without_x = []
            group_with_x = []

            # divide sums into two groups
            for s in sums:
                if count[s] == 0:
                    continue

                # s belongs to group_without_x
                group_without_x.append(s)
                count[s] -= 1

                # s + x must exist in the multiset
                count[s + x] -= 1
                group_with_x.append(s + x)

            # Decide whether x is positive or negative
            # The empty subset (0) must be in group_without_x
            if 0 in group_without_x:
                # x is positive
                result.append(x)
                sums = group_without_x
            else:
                # x is negative
                result.append(-x)
                sums = group_with_x

            # Prepare for next iteration
            sums.sort()

        return result
