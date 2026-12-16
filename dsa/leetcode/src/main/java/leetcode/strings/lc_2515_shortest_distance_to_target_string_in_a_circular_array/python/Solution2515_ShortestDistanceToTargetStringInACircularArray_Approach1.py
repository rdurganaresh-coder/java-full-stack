# Problem: Shortest Distance to Target String in a Circular Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1:
    def closestTarget(
        self, words: List[str], target: str, startIndex: int
    ) -> int:
        ans = n = len(words)
        for i, word in enumerate(words):
            if word == target:
                ans = min(ans, abs(i - startIndex), n - abs(i - startIndex))
        return ans if ans < n else -1
