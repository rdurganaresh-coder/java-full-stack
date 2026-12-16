# Problem: Count Subarrays of Length Three With a Condition
# Approach: 🔥 AOT: COUNT GOOD SQUADS!? TATAKAE⚔️ | Non-Anime & Anime Friendly 🔥
# Source: https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3:
    def countSubarrays(self, nums: List[int]) -> int:
        count = 0  # Count of Good Squads
        n = len(nums)

        # Check each group of 3 consecutive soldiers
        for i in range(n - 2):
            first = nums[i]
            middle = nums[i + 1]
            third = nums[i + 2]

            # Check if the squad is a Good Squad
            if (first + third) * 2 == middle:
                count += 1  # Good Squad!

        return count  # Return total Good Squads count
