# Problem: Merge Two 2D Arrays by Summing Values
# Approach: Beats 100% | Merge Two 2D Arrays by Summing Values | Optimized Approach
# Source: https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2570_MergeTwo2dArraysBySummingValues_Approach3:
    def mergeArrays(self, nums1: List[List[int]], nums2: List[List[int]]) -> List[List[int]]:
        result = []
        i, j = 0, 0

        while i < len(nums1) and j < len(nums2):
            if nums1[i][0] == nums2[j][0]:
                result.append([nums1[i][0], nums1[i][1] + nums2[j][1]])
                i += 1
                j += 1
            elif nums1[i][0] < nums2[j][0]:
                result.append(nums1[i])
                i += 1
            else:
                result.append(nums2[j])
                j += 1

        result.extend(nums1[i:])
        result.extend(nums2[j:])

        return result
