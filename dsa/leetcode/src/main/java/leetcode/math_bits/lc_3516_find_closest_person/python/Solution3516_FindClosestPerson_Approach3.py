# Problem: Find Closest Person
# Approach: Find Closest Person | using Bitwise Logic 100% | 0ms
# Source: https://leetcode.com/problems/find-closest-person/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3516_FindClosestPerson_Approach3:
    def findClosest(self, x: int, y: int, z: int) -> int:
        d = (x - y) * (x + y - 2 * z)
        return (d != 0) << (d > 0)
