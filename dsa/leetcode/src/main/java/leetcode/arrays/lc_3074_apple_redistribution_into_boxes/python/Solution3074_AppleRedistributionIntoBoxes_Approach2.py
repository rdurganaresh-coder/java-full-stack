# Problem: Apple Redistribution into Boxes
# Approach: Greedy sort vs counting sort|beats 100%
# Source: https://leetcode.com/problems/apple-redistribution-into-boxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3074_AppleRedistributionIntoBoxes_Approach2:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:
        az=sum(apple)
        for i, x in enumerate(sorted(capacity, reverse=True)):
            az-=x
            if az<=0: return i+1
        return -1
