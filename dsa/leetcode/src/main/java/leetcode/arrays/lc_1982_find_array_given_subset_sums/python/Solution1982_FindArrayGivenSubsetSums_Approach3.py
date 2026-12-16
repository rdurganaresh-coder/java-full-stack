# Problem: Find Array Given Subset Sums
# Approach: Find Array Given Subset Sums OR Recover Original Array from Subset Sums
# Source: https://leetcode.com/problems/find-array-given-subset-sums/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1982_FindArrayGivenSubsetSums_Approach3:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        # Step 1: sort the subset sums to find the smallest differences
        sums.sort()

        # Base case: if n == 1, just return the non-zero element
        if n == 1:
            return [sums[1]] if sums[0] == 0 else [sums[0]]  

        # Step 2: candidate element is the difference between smallest sums
        x = sums[1] - sums[0]

        # Step 3: use Counter to keep track of available sums
        counter = Counter(sums)
        without_x = []  # sums that do NOT include the candidate x

        # Step 4: group sums into those with x and without x
        for s in sums:
            if counter[s] > 0:
                without_x.append(s)       # sum without x
                counter[s] -= 1
                counter[s + x] -= 1       # remove the pair sum that includes x

        # Step 5: decide if the candidate element is positive or negative
        if 0 in without_x:
            # x is positive
            return [x] + self.recoverArray(n - 1, without_x)
        else:
            # x is negative
            with_x = [s + x for s in without_x]
            return [-x] + self.recoverArray(n - 1, with_x)
