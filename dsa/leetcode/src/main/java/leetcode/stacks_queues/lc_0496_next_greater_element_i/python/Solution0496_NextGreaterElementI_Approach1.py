# Problem: Next Greater Element I
# Approach: 【Video】Brute Force & Monotonic Stack
# Source: https://leetcode.com/problems/next-greater-element-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0496_NextGreaterElementI_Approach1:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        res = []

        for target in nums1:
            ng = -1
            target_found = False

            for num in nums2:
                if num == target:
                    target_found = True
                elif target_found:
                    if num > target:
                        ng = num
                        break

            res.append(ng)

        return res
