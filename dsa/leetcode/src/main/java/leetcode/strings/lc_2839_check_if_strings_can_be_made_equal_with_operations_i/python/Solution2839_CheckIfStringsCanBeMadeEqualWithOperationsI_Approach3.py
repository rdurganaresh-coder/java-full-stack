# Problem: Check if Strings Can be Made Equal With Operations I
# Approach: 【Video】Even group and Odd group
# Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3:
    def canBeEqual(self, s1: str, s2: str) -> bool:
        return sorted(s1[::2]) == sorted(s2[::2]) and sorted(s1[1::2]) == sorted(s2[1::2])
