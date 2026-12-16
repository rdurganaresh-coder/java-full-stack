# Problem: Longest Harmonious Subsequence
# Approach: Hash table vs Sort+sliding window or binay search|C++100%|Py3 89.8%
# Source: https://leetcode.com/problems/longest-harmonious-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0594_LongestHarmoniousSubsequence_Approach2:
    def findLHS(self, nums: List[int]) -> int:
        n=len(nums)
        if n==1: return 0
        freq=Counter(nums)
        if len(freq)==1: return 0
        maxLen=0
        for x, f in freq.items():
            if x-1 in freq:
                maxLen=max(maxLen, f+freq[x-1])
        return maxLen
