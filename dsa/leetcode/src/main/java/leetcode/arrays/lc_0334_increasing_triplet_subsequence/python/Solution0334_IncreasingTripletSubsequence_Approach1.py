# Problem: Increasing Triplet Subsequence
# Approach: ✅ Beats 100% | |  Easy to understand ✅
# Source: https://leetcode.com/problems/increasing-triplet-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0334_IncreasingTripletSubsequence_Approach1:
    def increasingTriplet(self, nums):
        first = float('inf')
        second = float('inf')
        for n in nums:
            if n <= first:
                first = n
            elif n <= second:
                second = n
            else:
                return True
        return False
