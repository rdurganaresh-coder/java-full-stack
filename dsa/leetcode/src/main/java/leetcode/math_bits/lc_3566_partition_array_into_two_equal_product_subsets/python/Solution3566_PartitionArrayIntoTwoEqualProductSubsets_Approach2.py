# Problem: Partition Array into Two Equal Product Subsets
# Approach: 🙂 Brute Force Recursion
# Source: https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach2:
    def checkEqualPartitions(self, nums: List[int], target: int) -> bool:
        N = len(nums)

        # Get total product of nums
        totalProd = 1
        for val in nums:
            totalProd *= val

        # There can be two subsets only if target^2 == total product
        if target**2 != totalProd:
            return False

        # Brute force to find any subset that multiplies to target
        def recursion(idx, curProd):
            if idx == N:
                return False

            if curProd == target:
                return True

            for jdx in range(idx+1, N):
                # Take idx
                newProd = curProd * nums[idx]
                if newProd == target:
                    return True
                hasTarget = recursion(jdx, newProd)
                if hasTarget:
                    return True

                # Don't take idx
                hasTarget = recursion(jdx, curProd)
                if hasTarget:
                    return True

            return False

        return recursion(0, 1)
