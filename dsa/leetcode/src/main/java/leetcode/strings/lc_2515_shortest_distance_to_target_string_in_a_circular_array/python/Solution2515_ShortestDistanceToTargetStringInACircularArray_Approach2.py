# Problem: Shortest Distance to Target String in a Circular Array
# Approach: Bidirectional search|beats 100%
# Source: https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2:
    def closestTarget(self, words: List[str], target: str, startIndex: int) -> int:
        n=len(words)
        n2=n//2+1
        for d in range(n2):
            l=startIndex-d if startIndex>=d else n+startIndex-d
            r=startIndex+d-n if startIndex+d>=n else startIndex+d
            if words[l]==target or words[r]==target: return d
        return -1
