# Problem: Build Array from Permutation
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/build-array-from-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1920_BuildArrayFromPermutation_Approach1:
    def buildArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        return [nums[nums[_]] for _ in range(n)]
