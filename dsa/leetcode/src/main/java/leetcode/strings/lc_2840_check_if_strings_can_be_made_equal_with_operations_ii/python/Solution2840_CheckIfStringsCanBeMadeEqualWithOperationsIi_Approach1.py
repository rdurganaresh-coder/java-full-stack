# Problem: Check if Strings Can be Made Equal With Operations II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1:
    def checkStrings(self, s1: str, s2: str) -> bool:
        return Counter(s1[::2]) == Counter(s2[::2]) and Counter(
            s1[1::2]
        ) == Counter(s2[1::2])
