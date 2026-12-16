# Problem: Find Array Given Subset Sums
# Approach: Simple solution by DP in Python3
# Source: https://leetcode.com/problems/find-array-given-subset-sums/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution1982_FindArrayGivenSubsetSums_Approach1:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        sums.sort()
        res = []

        for _ in range(n):
            # The difference between the smallest two sums is a candidate element
            d = sums[1] - sums[0]

            # Partition the sums into two halves
            left_part = []
            right_part = []
            count = Counter(sums)

            # Greedily pair up sums that differ by exactly 'd'
            for s in sums:
                if count[s] > 0:
                    left_part.append(s)
                    right_part.append(s + d)
                    count[s] -= 1
                    count[s + d] -= 1

            # Check if 0 is in the left partition to determine the sign of d
            # If 0 is in left_part, then 'd' is the original element.
            # If not, '-d' is the original element and we use right_part for the next iteration.
            if 0 in Counter(left_part):
                res.append(d)
                sums = left_part
            else:
                res.append(-d)
                sums = right_part

        return res
