# Problem: Find the Number of Good Pairs I
# Approach: easy to understand python 3
# Source: https://leetcode.com/problems/find-the-number-of-good-pairs-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3162_FindTheNumberOfGoodPairsI:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], k: int) -> int:
        n = len(nums1)
        m = len(nums2)
        count = 0
        for i in range(n):
            for j in range(m):
                if nums1[i]%(nums2[j]*k)==0:
                    count += 1
        return count
