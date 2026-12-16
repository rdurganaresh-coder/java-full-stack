# Problem: How Many Numbers Are Smaller Than the Current Number
# Approach: The Worst Solution (Beats Nobody)
# Source: https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber:
    def smallerNumbersThanCurrent(self, nums: List[int]) -> List[int]:

        res = []
        i = j = 0
        n = len(nums)
        count = 0
        while j < n:

            if i < n and nums[j] > nums[i]:
                count+=1
                i+=1
            elif i < n and nums[j] <= nums[i]:
                i+=1
            elif i == n:
                res.append(count)
                count = 0
                i = 0
                j +=1
        return res
