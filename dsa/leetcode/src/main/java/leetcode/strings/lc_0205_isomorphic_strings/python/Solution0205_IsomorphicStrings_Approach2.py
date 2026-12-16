# Problem: Isomorphic Strings
# Approach: simple solution
# Source: https://leetcode.com/problems/isomorphic-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0205_IsomorphicStrings_Approach2:
    def isIsomorphic(self, s: str, t: str) -> bool:
        map_s_t = {}
        map_t_s = {}

        for sc, tc in zip(s, t):
            if sc in map_s_t and map_s_t[sc] != tc:
                return False
            if tc in map_t_s and map_t_s[tc] != sc:
                return False
            map_s_t[sc] = tc
            map_t_s[tc] = sc

        return True
