# Problem: Longest Subarray With Maximum Bitwise AND
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1:
    def longestSubarray(self, nums: List[int]) -> int:
        max_val = ans = current_streak = 0
        for num in nums:
            if max_val < num:
                max_val = num
                ans = current_streak = 0

            if max_val == num:
                current_streak += 1
            else:
                current_streak = 0

            ans = max(ans, current_streak)
        return ans
