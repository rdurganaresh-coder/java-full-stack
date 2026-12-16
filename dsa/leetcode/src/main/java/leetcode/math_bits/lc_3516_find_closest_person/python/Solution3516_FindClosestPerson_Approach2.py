# Problem: Find Closest Person
# Approach: Several 1-line codes vs Math sol||Beats 100%
# Source: https://leetcode.com/problems/find-closest-person/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3516_FindClosestPerson_Approach2:
    def findClosest(self, x: int, y: int, z: int) -> int:
        return 0 if abs(x-z)==abs(y-z) else 2-(abs(x-z)<abs(y-z))
