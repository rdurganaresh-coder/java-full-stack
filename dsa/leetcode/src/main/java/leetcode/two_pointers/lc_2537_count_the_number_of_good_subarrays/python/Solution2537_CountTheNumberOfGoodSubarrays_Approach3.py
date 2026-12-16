# Problem: Count the Number of Good Subarrays
# Approach: 🔥🌀 NARUTO VIDEO/SHORTS (🛑 STOP MEMORIZING) 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠
# Source: https://leetcode.com/problems/count-the-number-of-good-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2537_CountTheNumberOfGoodSubarrays_Approach3:
    def countGood(self, nums: List[int], k: int) -> int:
        from collections import defaultdict
        freq = defaultdict(int)  # Kakashi’s logbook
        left = 0
        pairs = 0
        ans = 0

        # Naruto dashes through nums
        for right in range(len(nums)):
            val = nums[right]
            pairs += freq[val]  # More clones = more support pairs
            freq[val] += 1

            # While support ≥ k, Sasuke trims front
            while pairs >= k:
                ans += len(nums) - right
                out = nums[left]
                freq[out] -= 1
                pairs -= freq[out]
                left += 1
        return ans
