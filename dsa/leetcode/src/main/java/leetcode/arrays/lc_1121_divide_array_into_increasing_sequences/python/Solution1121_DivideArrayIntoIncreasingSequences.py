# Problem: Divide Array Into Increasing Sequences
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/divide-array-into-increasing-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1121_DivideArrayIntoIncreasingSequences:
    def canDivideIntoSubsequences(self, nums: List[int], k: int) -> bool:
        pre = nums[0]
        cnt = 0
        for n in nums:
            if pre == n:
                cnt += 1
            else:
                pre = n
                cnt = 1
            if cnt * k > len(nums):
                return False
        return True
