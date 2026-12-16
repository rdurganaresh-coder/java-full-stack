# Problem: Contains Duplicate
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/contains-duplicate/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0217_ContainsDuplicate_Approach2:
    def containsDuplicate(self, nums: List[int]) -> bool:
        hashset = set()

        for n in nums:
            if n in hashset:
                return True
            hashset.add(n)
        return False
