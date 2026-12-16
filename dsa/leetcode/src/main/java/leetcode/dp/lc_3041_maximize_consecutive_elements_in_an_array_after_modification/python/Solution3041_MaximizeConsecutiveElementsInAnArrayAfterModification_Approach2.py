# Problem: Maximize Consecutive Elements in an Array After Modification
# Approach: ✅ Keep or Bump | Beats 100%
# Source: https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2:
    def maxSelectedElements(self, nums: list[int]) -> int:
        best = keep = bump = 1
        last = -10
        for x in sorted(nums):
            match x - last:
                case 0: bump = keep + 1  # x repeat: bump it on top of keep
                case 1: keep, bump = keep + 1, bump + 1  # x extends keep, x + 1 extends bump
                case 2: keep, bump = bump + 1, 1  # x extends bump, x + 1 starts over
                case _: keep = bump = 1
            best, last = max(best, keep, bump), x
        return best
