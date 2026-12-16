# Problem: Longest Subarray With Maximum Bitwise AND
# Approach: Simple Solution
# Source: https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach3(object):
    def longestSubarray(self, nums):
        ans, cnt = 0, 0

        max_element = max(nums)
        for num in nums:
            if num == max_element:
                cnt += 1
            else:
                cnt = 0
            ans = max(ans, cnt)
        return ans
