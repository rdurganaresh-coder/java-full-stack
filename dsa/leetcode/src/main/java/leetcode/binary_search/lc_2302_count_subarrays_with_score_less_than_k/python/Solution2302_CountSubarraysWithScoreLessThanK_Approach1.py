# Problem: Count Subarrays With Score Less Than K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-subarrays-with-score-less-than-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2302_CountSubarraysWithScoreLessThanK_Approach1:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        n = len(nums)
        res, total = 0, 0
        i = 0
        for j in range(n):
            total += nums[j]
            while i <= j and total * (j - i + 1) >= k:
                total -= nums[i]
                i += 1
            res += j - i + 1
        return res
