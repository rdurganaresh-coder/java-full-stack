# Problem: Count Subarrays With Fixed Bounds
# Approach:  ✅💻Single-Pass 💯🚀+ Boundary Tracking 📌+ Subarray Counting 🧩|⚡CLEAN & EASY✅【C++/Py3/Java/JS】
# Source: https://leetcode.com/problems/count-subarrays-with-fixed-bounds/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2444_CountSubarraysWithFixedBounds_Approach1:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        pMin = pMax = bad = -1
        ans = 0

        for i, num in enumerate(nums):
            if num == minK:
                pMin = i
            if num == maxK:
                pMax = i
            if num < minK or num > maxK:
                bad = i
            if pMin != -1 and pMax != -1:
                ans += max(0, min(pMin, pMax) - bad)

        return ans
