# Problem: Count Subarrays With Score Less Than K
# Approach: 🔥 AOT 2 Methods 💯: SUBARRAY COUNTING WARS!? TATAKAE⚔️ | Non-Anime & Anime Friendly 🔥
# Source: https://leetcode.com/problems/count-subarrays-with-score-less-than-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2302_CountSubarraysWithScoreLessThanK_Approach3:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        start = 0
        sum_ = 0
        count = 0

        for end in range(len(nums)):
            sum_ += nums[end]

            while sum_ * (end - start + 1) >= k:
                sum_ -= nums[start]
                start += 1

            count += (end - start + 1)

        return count
