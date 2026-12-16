# Problem: Semi-Ordered Permutation
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/semi-ordered-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2717_SemiOrderedPermutation:
    def semiOrderedPermutation(self, nums: list[int]) -> int:
        n = len(nums)
        first = nums.index(1)
        last = nums.index(n)
        return first + (n - 1 - last) if first <= last else first + (n - 1 - last) - 1
