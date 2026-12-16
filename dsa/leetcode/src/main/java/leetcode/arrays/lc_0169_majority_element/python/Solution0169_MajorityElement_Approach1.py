# Problem: Majority Element
# Approach: 【Video】2 solutions using HashMap - O(n) space and without HashMap - O(1) space
# Source: https://leetcode.com/problems/majority-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0169_MajorityElement_Approach1:
    def majorityElement(self, nums: List[int]) -> int:
        hash = {}
        res = majority = 0

        for n in nums:
            hash[n] = 1 + hash.get(n, 0)
            if hash[n] > majority:
                res = n
                majority = hash[n]

        return res
