# Problem: Find the Distance Value Between Two Arrays
# Approach: God is Great 515
# Source: https://leetcode.com/problems/find-the-distance-value-between-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3:
    def findTheDistanceValue(self, arr1: List[int], arr2: List[int], d: int) -> int:
        count=0
        for i in arr1:
            for j in arr2:
                if abs(i-j)<=d:
                    count+=1
                    break
        return len(arr1)-count
  #please upvote me it would encourage me alot
