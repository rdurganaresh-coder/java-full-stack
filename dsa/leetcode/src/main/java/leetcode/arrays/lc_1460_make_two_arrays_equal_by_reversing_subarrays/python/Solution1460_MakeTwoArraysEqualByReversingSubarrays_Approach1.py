# Problem: Make Two Arrays Equal by Reversing Subarrays
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1:
    def canBeEqual(self, target: List[int], arr: List[int]) -> bool:
        arr.sort()
        target.sort()
        for i in range(len(arr)):
            if arr[i] != target[i]:
                return False
        return True
