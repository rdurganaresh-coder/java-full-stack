# Problem: Smallest Substring With Identical Characters I
# Approach: Python3 || 9 lines, binary search  || T/S: 72% / 91%
# Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2:
    def minLength(self, s: str, numOps: int) -> int:

        def valid(len_str: int)-> bool:
            if len_str == 1:
                sm = sum(map(lambda x: sum(x) % 2, enumerate(s)))
                return min(sm, n - sm) <= numOps

            return sum(g//(len_str + 1) for g in grp_len) <= numOps    


        n = len(s)
        s = list(map(int,s))

        grp_len = [len(list(grp)) for _, grp in groupby(s)]
        return bisect_left(range(1, n + 1), True, key = valid) + 1
