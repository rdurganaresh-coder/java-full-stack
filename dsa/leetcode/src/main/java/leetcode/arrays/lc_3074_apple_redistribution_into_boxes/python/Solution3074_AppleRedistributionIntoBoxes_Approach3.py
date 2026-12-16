# Problem: Apple Redistribution into Boxes
# Approach: Python 3   ||   Two Versions   ||   T/S: 99% / 98%
# Source: https://leetcode.com/problems/apple-redistribution-into-boxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3074_AppleRedistributionIntoBoxes_Approach3:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:

        appleCount = sum(apple)
        capacity.sort(reverse = True)

        for boxCnt, boxCap in enumerate(capacity):

            appleCount-= boxCap

            if appleCount <= 0:
                return boxCnt + 1
