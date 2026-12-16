# Problem: Smallest Subarrays With Maximum Bitwise OR
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1:
    def smallestSubarrays(self, nums: List[int]) -> List[int]:
        n = len(nums)
        pos = [-1] * 31
        ans = [0] * n
        for i in range(n - 1, -1, -1):
            j = i
            for bit in range(31):
                if (nums[i] & (1 << bit)) == 0:
                    if pos[bit] != -1:
                        j = max(j, pos[bit])
                else:
                    pos[bit] = i
            ans[i] = j - i + 1
        return ans
