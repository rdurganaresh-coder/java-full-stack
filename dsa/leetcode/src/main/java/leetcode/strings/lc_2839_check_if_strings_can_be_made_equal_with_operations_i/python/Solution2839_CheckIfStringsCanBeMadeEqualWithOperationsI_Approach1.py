# Problem: Check if Strings Can be Made Equal With Operations I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1:
    def canBeEqual(self, s1: str, s2: str) -> bool:
        if s1 == s2:
            return True
        elif (
            s1[0] == s2[2]
            and s1[2] == s2[0]
            and s1[1] == s2[3]
            and s1[3] == s2[1]
        ):
            return True
        elif (
            s1[0] == s2[0]
            and s1[2] == s2[2]
            and s1[1] == s2[3]
            and s1[3] == s2[1]
        ):
            return True
        elif (
            s1[1] == s2[1]
            and s1[3] == s2[3]
            and s1[0] == s2[2]
            and s1[2] == s2[0]
        ):
            return True
        return False
