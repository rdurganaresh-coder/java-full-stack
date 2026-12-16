# Problem: Find the Number of Copy Arrays
# Approach: Python3 || 8 lines,  iteration || T/S: 99% / 99%
# Source: https://leetcode.com/problems/find-the-number-of-copy-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3468_FindTheNumberOfCopyArrays_Approach1:
    def countArrays(self, original: List[int], 
                          bounds: List[List[int]]) -> int:

        left, rght = bounds[0]
        shifts = [orig - original[0] for orig in original]

        for (leftBound, rghtBound), shift in zip(bounds, shifts):

            leftBound-= shift
            rghtBound-= shift

            left, rght = max(left, leftBound), min(rght, rghtBound)

            if left > rght: return 0 

        return rght+1 - left
