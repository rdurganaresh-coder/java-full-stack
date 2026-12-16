# Problem: Partition Array into Two Equal Product Subsets
# Approach: Python3 ||  Now Passes 720 || T/S : 99% / 96%
# Source: https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1: # June 12, 2025 Revision
    def checkEqualPartitions(self, nums: List[int], target: int) -> bool:

        nums.sort()
        if nums[-1] > target: return False

        accumProd = list(accumulate(nums, mul))
        if accumProd[-1] != target * target: return False

        mid = (len(nums)+1)//2 
        for prod in accumProd[ :mid]:
            if prod > target: return False

        return True
