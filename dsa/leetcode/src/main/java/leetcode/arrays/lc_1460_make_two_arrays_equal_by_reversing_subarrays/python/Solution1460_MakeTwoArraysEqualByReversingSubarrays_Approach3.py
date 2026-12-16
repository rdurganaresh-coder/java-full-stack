# Problem: Make Two Arrays Equal by Reversing Subarrays
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3:
    def canBeEqual(self, target: List[int], arr: List[int]) -> bool:
        # Frequency count for arr
        arrFreq = {}
        for num in arr:
            arrFreq[num] = arrFreq.get(num, 0) + 1

        for num in target:
            # If num does not appear in target, then arrays are not equal
            if num not in arrFreq:
                return False

            # Decrement the frequency count for num and
            # remove key if the count goes to 0
            arrFreq[num] -= 1
            if arrFreq[num] == 0:
                del arrFreq[num]
        return len(arrFreq) == 0
