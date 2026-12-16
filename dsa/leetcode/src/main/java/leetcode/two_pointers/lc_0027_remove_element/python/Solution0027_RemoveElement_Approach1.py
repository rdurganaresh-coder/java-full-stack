# Problem: Remove Element
# Approach: 【Video】Step by Step explanation
# Source: https://leetcode.com/problems/remove-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0027_RemoveElement_Approach1:
    def removeElement(self, nums: List[int], val: int) -> int:
        k = 0

        for i in range(len(nums)):
            if nums[i] != val:
                nums[k] = nums[i]
                k += 1

        return k
