# Problem: Find Subsequence of Length K With the Largest Sum
# Approach: nth_element & (counting)sort||C++100% Py3 1-line
# Source: https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2:
    def maxSubsequence(self, nums: List[int], k: int) -> List[int]:
        n=len(nums)
        nidx=[]
        for i, x in enumerate(nums):
            nidx.append((x, i))
        nidx.sort(reverse=True)
        return [info[0] for info in sorted(nidx[:k], key=lambda info: info[1])]
