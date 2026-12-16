# Problem: Minimize Maximum Pair Sum in Array
# Approach: (Counting/radix) sort +Greedy 2-pointer with Math proof|beats 100%
# Source: https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1877_MinimizeMaximumPairSumInArray_Approach2:
    def minPairSum(self, nums: List[int]) -> int:
        return nums.sort() or max(nums[i]+nums[-1-i] for i in range((len(nums)>>1)+1))
