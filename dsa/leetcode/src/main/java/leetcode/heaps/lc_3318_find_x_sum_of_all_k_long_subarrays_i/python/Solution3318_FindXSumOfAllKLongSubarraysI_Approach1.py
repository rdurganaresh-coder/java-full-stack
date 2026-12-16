# Problem: Find X-Sum of All K-Long Subarrays I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3318_FindXSumOfAllKLongSubarraysI_Approach1:
    def findXSum(self, nums: List[int], k: int, x: int) -> List[int]:
        n = len(nums)
        ans = list()
        for i in range(n - k + 1):
            cnt = Counter(nums[i : i + k])
            freq = sorted(cnt.items(), key=lambda item: (-item[1], -item[0]))
            xsum = sum(key * value for key, value in freq[:x])
            ans.append(xsum)
        return ans
