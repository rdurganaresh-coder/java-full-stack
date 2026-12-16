# Problem: Maximum Distance Between a Pair of Values
# Approach: solved using two pointer | video solution available
# Source: https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1:
    def maxDistance(self, nums1: List[int], nums2: List[int]) -> int:
        i, j = 0, 0
        ans = 0

        while i < len(nums1) and j < len(nums2):
            if nums1[i] <= nums2[j]:
                ans = max(ans, j - i)
                j += 1
            else:
                i += 1
                if i > j:
                    j = i

        return ans
