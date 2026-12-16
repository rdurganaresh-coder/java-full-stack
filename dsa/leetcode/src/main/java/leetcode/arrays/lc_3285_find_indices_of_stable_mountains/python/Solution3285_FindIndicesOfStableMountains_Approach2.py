# Problem: Find Indices of Stable Mountains
# Approach: 🏔️ Stable Mountains – Simple One-Pass Approach
# Source: https://leetcode.com/problems/find-indices-of-stable-mountains/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3285_FindIndicesOfStableMountains_Approach2:
    def stableMountains(self, height: List[int], threshold: int) -> List[int]:
        lst = []

        for i in range(1,len(height)):

            if  height[i-1] > threshold:
                lst.append(i)
        return lst
