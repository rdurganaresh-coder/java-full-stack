# Problem: Find Subarrays With Equal Sum
# Approach: Find Subarray with Equal Sum || Python || Easy Solution
# Source: https://leetcode.com/problems/find-subarrays-with-equal-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2395_FindSubarraysWithEqualSum_Approach3:
    def findSubarrays(self, nums: List[int]) -> bool:
        n = len(nums)
        seen_sum = set()

        for i in range(n-1):
            pair_sum = nums[i] + nums[i+1]

            if pair_sum in seen_sum:
                return True

            seen_sum.add(pair_sum)


        return False
