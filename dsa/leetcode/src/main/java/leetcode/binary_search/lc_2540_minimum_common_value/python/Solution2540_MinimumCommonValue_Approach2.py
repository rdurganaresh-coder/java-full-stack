# Problem: Minimum Common Value
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-common-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2540_MinimumCommonValue_Approach2:
    def getCommon(self, nums1: List[int], nums2: List[int]) -> int:
        set1 = set(nums1)
        set2 = set(nums2)
        common = set1.intersection(set2)

        if common:
            return min(common)
        else: 
            return -1
