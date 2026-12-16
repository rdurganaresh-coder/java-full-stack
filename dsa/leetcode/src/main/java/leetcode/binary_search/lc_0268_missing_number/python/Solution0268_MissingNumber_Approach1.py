# Problem: Missing Number
# Approach: 【Video】Using index numbers
# Source: https://leetcode.com/problems/missing-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0268_MissingNumber_Approach1:
    def missingNumber(self, nums: List[int]) -> int:
        res = len(nums)

        for i in range(len(nums)):
            res += i - nums[i]

        return res
