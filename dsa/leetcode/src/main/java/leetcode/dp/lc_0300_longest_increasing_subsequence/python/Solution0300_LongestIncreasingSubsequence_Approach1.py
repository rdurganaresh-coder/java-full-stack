# Problem: Longest Increasing Subsequence
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/longest-increasing-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0300_LongestIncreasingSubsequence_Approach1:
    def lengthOfLIS(self, a: List[int]) -> int:
        return len(reduce(lambda l,v:l[:(i:=bisect_left(l,v))]+[v]+l[i+1:],a,[]))
