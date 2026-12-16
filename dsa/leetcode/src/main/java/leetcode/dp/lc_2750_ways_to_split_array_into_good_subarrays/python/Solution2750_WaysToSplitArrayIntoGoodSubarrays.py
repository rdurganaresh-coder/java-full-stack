# Problem: Ways to Split Array Into Good Subarrays
# Approach: O(n) Count Gaps Between 1's
# Source: https://leetcode.com/problems/ways-to-split-array-into-good-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2750_WaysToSplitArrayIntoGoodSubarrays:
    def numberOfGoodSubarraySplits(self, nums: List[int]) -> int:       
        last_idx = -1
        ans = 1
        mod = 1_000_000_007

        for i in range(len(nums)):
            if last_idx == -1 and nums[i] == 1:
                last_idx = i
            elif last_idx != -1 and nums[i] == 1:
                ans = (ans * (i - last_idx)) % mod
                last_idx = i

        return ans if last_idx != -1 else 0
