# Problem: Rearrange Array Elements by Sign
# Approach: Interview Approach - Follow Up Question
# Source: https://leetcode.com/problems/rearrange-array-elements-by-sign/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2149_RearrangeArrayElementsBySign_Approach2:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [0] * n
        pos, neg = 0, 1
        for i in range(n):
            if nums[i] >= 0:
                ans[pos] = nums[i]
                pos += 2
            else:
                ans[neg] = nums[i]
                neg += 2
        return ans
