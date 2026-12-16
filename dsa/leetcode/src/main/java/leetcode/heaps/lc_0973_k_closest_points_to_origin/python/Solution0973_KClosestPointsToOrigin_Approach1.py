# Problem: K Closest Points to Origin
# Approach: Beats 100% | All Approaches Explained| MaxHeap| Sorting| C++| Java | Python
# Source: https://leetcode.com/problems/k-closest-points-to-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0973_KClosestPointsToOrigin_Approach1:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        points.sort(key=lambda p: p[0]**2 + p[1]**2)
        return points[:k]
