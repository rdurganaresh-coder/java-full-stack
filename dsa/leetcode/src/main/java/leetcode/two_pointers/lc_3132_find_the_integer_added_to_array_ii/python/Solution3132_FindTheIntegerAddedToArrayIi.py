# Problem: Find the Integer Added to Array II
# Approach: Python3 | 3 Smallest Candidates + Counter Containment | O(n)
# Source: https://leetcode.com/problems/find-the-integer-added-to-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3132_FindTheIntegerAddedToArrayIi:
    def minimumAddedInteger(self, nums1: List[int], nums2: List[int]) -> int:
        c2, m = Counter(nums2), min(nums2)
        for v in sorted(heapq.nsmallest(3, nums1), reverse=True):
            diff = m - v
            if c2 <= Counter(x + diff for x in nums1):
                return diff
