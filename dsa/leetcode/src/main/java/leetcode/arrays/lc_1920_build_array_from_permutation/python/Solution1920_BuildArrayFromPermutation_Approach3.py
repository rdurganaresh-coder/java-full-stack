# Problem: Build Array from Permutation
# Approach: 1 pass/1-liner vs space O(1)||beats 100%
# Source: https://leetcode.com/problems/build-array-from-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1920_BuildArrayFromPermutation_Approach3:
    def buildArray(self, nums: List[int]) -> List[int]:
        return [nums[x] for x in nums]
