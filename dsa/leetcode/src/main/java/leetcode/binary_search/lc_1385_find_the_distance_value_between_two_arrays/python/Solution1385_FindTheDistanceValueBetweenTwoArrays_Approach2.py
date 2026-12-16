# Problem: Find the Distance Value Between Two Arrays
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-the-distance-value-between-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2:
    def findTheDistanceValue(
        self, arr1: List[int], arr2: List[int], d: int
    ) -> int:
        arr2.sort()
        cnt = 0
        for x in arr1:
            p = bisect.bisect_left(arr2, x)
            if p == len(arr2) or abs(x - arr2[p]) > d:
                if p == 0 or abs(x - arr2[p - 1]) > d:
                    cnt += 1
        return cnt
