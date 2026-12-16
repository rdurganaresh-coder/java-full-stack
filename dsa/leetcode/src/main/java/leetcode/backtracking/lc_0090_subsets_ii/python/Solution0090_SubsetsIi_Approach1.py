# Problem: Subsets II
# Approach: 【Video】Sorting the input array to remove duplicate subsets
# Source: https://leetcode.com/problems/subsets-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0090_SubsetsIi_Approach1:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        res = []
        subset = []
        nums.sort()

        def create_subset(i):
            if i == len(nums):
                res.append(subset[:])
                return

            subset.append(nums[i])
            create_subset(i+1)
            subset.pop()

            while i + 1 < len(nums) and nums[i] == nums[i+1]:
                i += 1

            create_subset(i+1)

        create_subset(0)
        return res
