# Problem: Maximize Subarray Sum After Removing All Occurrences of One Element
# Approach: Python3 | logically explained
# Source: https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2:
    def maxSubarraySum(self, nums: List[int]) -> int:
        if all([n<=0 for n in nums]): 
            return max(nums)

        ans = -inf
        prefix = 0
        lowest = inf

        F = defaultdict(int)
        # lowest prefix sum with one element removal
        L = defaultdict(int)

        # max effect of removing one element removal
        mx = 0

        for i, n in enumerate(nums):
            prefix += n

            # find minimum prefix sum with one element removal
            if n<0:
                L[n] = min(L[n], lowest-F[n])
                F[n] += n

                # we want to minimize F[n]+L[n] because if we remove all n
                # the max range sum at current pos will be `prefix - (F[n] + L[n])`
                mx = min(mx, F[n]+L[n])

            lowest = min(lowest, prefix)

            ans = max(ans, prefix-mx)

        return ans
