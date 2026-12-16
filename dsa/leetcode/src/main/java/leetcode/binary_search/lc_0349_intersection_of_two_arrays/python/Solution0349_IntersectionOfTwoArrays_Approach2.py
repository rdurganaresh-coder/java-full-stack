# Problem: Intersection of Two Arrays
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/intersection-of-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0349_IntersectionOfTwoArrays_Approach2:
    def intersection(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """  
        set1 = set(nums1)
        set2 = set(nums2)
        return list(set2 & set1)
