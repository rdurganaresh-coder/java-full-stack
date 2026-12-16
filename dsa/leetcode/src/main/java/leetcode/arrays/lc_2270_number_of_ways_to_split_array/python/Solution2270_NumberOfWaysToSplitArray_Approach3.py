# Problem: Number of Ways to Split Array
# Approach: Prefix Sum with O(1) space||C++beats 100%
# Source: https://leetcode.com/problems/number-of-ways-to-split-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2270_NumberOfWaysToSplitArray_Approach3:
    def waysToSplitArray(self, nums: List[int]) -> int:
        n=len(nums)
        Sum=sum(nums)
        acc, cnt=0, 0
        for i in range(n-1):
            acc+=nums[i]
            cnt+=(2*acc>=Sum)
        return cnt
