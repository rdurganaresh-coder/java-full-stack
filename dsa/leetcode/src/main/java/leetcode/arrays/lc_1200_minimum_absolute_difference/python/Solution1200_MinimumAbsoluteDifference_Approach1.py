# Problem: Minimum Absolute Difference
# Approach: Simple Sort 🦉
# Source: https://leetcode.com/problems/minimum-absolute-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1200_MinimumAbsoluteDifference_Approach1:
    def minimumAbsDifference(self, arr: List[int]):
        arr.sort()
        min_diff = min(b - a for a, b in zip(arr, arr[1:]))
        return [[a, b] for a, b in zip(arr, arr[1:]) if b - a == min_diff]
