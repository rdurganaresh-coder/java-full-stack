# Problem: Make Two Arrays Equal by Reversing Subarrays
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2:
    def canBeEqual(self, target: List[int], arr: List[int]) -> bool:
        # Dictionary to maintain frequency count for arr
        arrFreq = {}
        for num in arr:
            if num not in arrFreq:
                arrFreq[num] = 1
            else:
                arrFreq[num] += 1

        # Dictionary to maintain frequency count for arr
        targetFreq = {}
        for num in target:
            if num not in targetFreq:
                targetFreq[num] = 1
            else:
                targetFreq[num] += 1

        # Number of distinct elements of the 2 arrays are not equal
        if len(arrFreq) != len(targetFreq):
            return False

        for key in arrFreq:
            # Frequency for num differs
            if arrFreq[key] != targetFreq.get(key, 0):
                return False

        return True
