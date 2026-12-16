# Problem: Find Common Elements Between Two Arrays
# Approach: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄
# Source: https://leetcode.com/problems/find-common-elements-between-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2956_FindCommonElementsBetweenTwoArrays_Approach1(object):
    def findIntersectionValues(self, nums1, nums2):
        left = 0
        right = 0

        for i in nums1:
            if i in nums2:
                left += 1

        for j in nums2:
            if j in nums1:
                right += 1

        return [left, right]
