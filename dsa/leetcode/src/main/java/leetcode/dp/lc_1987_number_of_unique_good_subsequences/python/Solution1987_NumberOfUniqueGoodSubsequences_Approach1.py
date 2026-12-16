# Problem: Number of Unique Good Subsequences
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/number-of-unique-good-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1987_NumberOfUniqueGoodSubsequences_Approach1:
    def numberOfUniqueGoodSubsequences(self, binary: str) -> int:
        a, b = 0, 0
        z = 0
        for c in binary:
            if c == '1':
                b = (a+b+1)%(10**9+7)
            else:
                a = (a+b)%(10**9+7)
                z = 1
        return (a+b+z)%(10**9+7)
