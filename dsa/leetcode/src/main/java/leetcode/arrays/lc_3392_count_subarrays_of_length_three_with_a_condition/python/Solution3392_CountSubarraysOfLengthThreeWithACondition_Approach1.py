# Problem: Count Subarrays of Length Three With a Condition
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1:
    def countSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 0
        for i in range(1, n - 1):
            if nums[i] == (nums[i - 1] + nums[i + 1]) * 2:
                ans += 1
        return ans
