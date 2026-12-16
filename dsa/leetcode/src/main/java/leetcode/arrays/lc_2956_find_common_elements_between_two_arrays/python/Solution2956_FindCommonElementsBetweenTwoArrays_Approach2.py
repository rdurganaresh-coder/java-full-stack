# Problem: Find Common Elements Between Two Arrays
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/find-common-elements-between-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2956_FindCommonElementsBetweenTwoArrays_Approach2:
    def findIntersectionValues(self, nums1: list[int], nums2: list[int]) -> list[int]:
        ans1, ans2 = 0, 0
        set1, set2 = set(nums1), set(nums2)
        for num in nums1:
            if num in set2:
                ans1 += 1
        for num in nums2:
            if num in set1:
                ans2 += 1
        return [ans1, ans2]
