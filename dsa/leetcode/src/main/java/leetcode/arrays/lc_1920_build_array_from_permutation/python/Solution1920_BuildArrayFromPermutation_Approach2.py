# Problem: Build Array from Permutation
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/build-array-from-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1920_BuildArrayFromPermutation_Approach2:
    def buildArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        # Build the final value on the first iteration
        for i in range(n):
            nums[i] += 1000 * (nums[nums[i]] % 1000)
        # Modified to final value on the second iteration
        for i in range(n):
            nums[i] //= 1000
        return nums
