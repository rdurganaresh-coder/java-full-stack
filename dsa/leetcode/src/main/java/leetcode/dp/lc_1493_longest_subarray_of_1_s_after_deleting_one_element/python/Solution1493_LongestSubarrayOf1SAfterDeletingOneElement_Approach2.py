# Problem: Longest Subarray of 1's After Deleting One Element
# Approach: Sliding window single loop without if||beats 100%
# Source: https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2:
    def longestSubarray(self, nums: List[int]) -> int:
        n, l, zeros, ans=len(nums), 0, 0, 0
        for r, x in enumerate(nums):
            zeros+=(x==0)
            if zeros>1:
                zeros-=(nums[l]==0)
                l+=1
            ans=max(ans, r-l)
        return ans
