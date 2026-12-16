# Problem: Find the Distance Value Between Two Arrays
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-distance-value-between-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1:
    def findTheDistanceValue(
        self, arr1: List[int], arr2: List[int], d: int
    ) -> int:
        cnt = 0
        for x in arr1:
            if all(abs(x - y) > d for y in arr2):
                cnt += 1
        return cnt
