# Problem: Minimize Maximum Pair Sum in Array
# Approach: B K's Solution (100% Beats✨|| O(n) & O(n log n) Solutions😎|| Two Approaches❤️)
# Source: https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1877_MinimizeMaximumPairSumInArray_Approach1:
    def minPairSum(self, nums: List[int]) -> int:
        min_val, max_val = float('inf'), float('-inf')
        freq = [0] * 100001
        for i in range (len(nums)):
            if nums[i] < min_val: min_val = nums[i]
            if nums[i] > max_val: max_val = nums[i]
            freq[nums[i]] += 1
        max_sum, l, r = 0, min_val, max_val
        while l <= r:
            if freq[l] == 0: l += 1
            elif freq[r] == 0: r -= 1
            else:
                max_sum = max(max_sum, l + r)
                freq[l] -= 1
                freq[r] -= 1
        return max_sum
