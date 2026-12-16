# Problem: Adjacent Increasing Subarrays Detection I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1:
    def hasIncreasingSubarrays(self, nums: List[int], k: int) -> bool:
        n = len(nums)
        cnt, precnt, ans = 1, 0, 0
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                cnt += 1
            else:
                precnt, cnt = cnt, 1
            ans = max(ans, min(precnt, cnt))
            ans = max(ans, cnt // 2)
        return ans >= k
