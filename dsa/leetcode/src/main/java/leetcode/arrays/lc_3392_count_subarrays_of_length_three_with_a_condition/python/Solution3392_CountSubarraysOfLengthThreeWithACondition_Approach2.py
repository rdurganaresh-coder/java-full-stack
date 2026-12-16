# Problem: Count Subarrays of Length Three With a Condition
# Approach: Simple Solution ||📏✨ Count Arithmetic Triplets in Array
# Source: https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2:
    def countSubarrays(self, nums: List[int]) -> int:
        count = 0
        for i in range(len(nums) - 2):
            if (nums[i] + nums[i+2]) * 2 == nums[i+1]:
                count += 1
        return count
