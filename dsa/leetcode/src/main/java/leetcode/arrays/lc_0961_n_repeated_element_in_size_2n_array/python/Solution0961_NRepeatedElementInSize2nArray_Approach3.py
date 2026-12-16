# Problem: N-Repeated Element in Size 2N Array
# Approach: B K's Solution (100% Beats🚀|| 0ms💢|| Majority Wins🎯)
# Source: https://leetcode.com/problems/n-repeated-element-in-size-2n-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0961_NRepeatedElementInSize2nArray_Approach3:
    def repeatedNTimes(self, nums: List[int]) -> int:
        n = len(nums) - 1
        if nums[0] == nums[n]:  return nums[0]
        for i in range(n):
            if nums[i] == nums[i + 1] or nums[i] == nums[i + 2]: return nums[i]
        return nums[0]
