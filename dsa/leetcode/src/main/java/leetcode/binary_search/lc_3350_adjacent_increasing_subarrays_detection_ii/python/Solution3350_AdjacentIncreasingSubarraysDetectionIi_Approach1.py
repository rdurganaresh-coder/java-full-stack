# Problem: Adjacent Increasing Subarrays Detection II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1:
    def maxIncreasingSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        cnt, precnt, ans = 1, 0, 0
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                cnt += 1
            else:
                precnt, cnt = cnt, 1
            ans = max(ans, min(precnt, cnt))
            ans = max(ans, cnt // 2)
        return ans
