# Problem: String Without AAA or BBB
# Approach: python3
# Source: https://leetcode.com/problems/string-without-aaa-or-bbb/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0984_StringWithoutAaaOrBbb_Approach3:
    def strWithout3a3b(self, a: int, b: int) -> str:
        res = ""
        prev_a = prev_b = 0

        while a > 0 or b > 0:
            if prev_a == 2 and b > 0:
                res += "b"
                b -= 1
                prev_b += 1
                prev_a = 0
            elif prev_b == 2 and a > 0:
                res += "a"
                a -= 1
                prev_a += 1
                prev_b = 0
            elif a > b and a > 0:
                res += "a"
                a -= 1
                prev_a += 1
            elif b > 0:
                res += "b"
                b -= 1
                prev_b += 1
        return res
