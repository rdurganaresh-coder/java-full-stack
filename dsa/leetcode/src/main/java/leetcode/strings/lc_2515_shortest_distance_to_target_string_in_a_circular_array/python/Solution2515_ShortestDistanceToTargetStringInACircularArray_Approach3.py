# Problem: Shortest Distance to Target String in a Circular Array
# Approach: Python 3   ||   two loops, one pass   ||   T/S: 99% / 99%
# Source: https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3:
    def closetTarget(self, words: List[str], 
                           target: str, startIndex: int) -> int:
        n = len(words)

        for left in range(n):
            if words[(startIndex + left) %n] == target: break
        else: return -1    

        for right in range(n):
            if words[(startIndex - right)%n] == target: break

        return  min(left, right)
