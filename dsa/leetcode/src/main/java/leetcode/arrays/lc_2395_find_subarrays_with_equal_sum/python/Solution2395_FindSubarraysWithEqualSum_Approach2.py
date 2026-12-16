# Problem: Find Subarrays With Equal Sum
# Approach: Hash Set of Adjacent Sums | C++ Java Python JS
# Source: https://leetcode.com/problems/find-subarrays-with-equal-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List


class Solution2395_FindSubarraysWithEqualSum_Approach2:
    def findSubarrays(self, nums: List[int]) -> bool:
        x = {}
        for i in range(len(nums) - 1):
            if x.get(nums[i] + nums[i + 1], 0) != 0:
                return True
            else:
                x[nums[i] + nums[i + 1]] = 1
        return False
