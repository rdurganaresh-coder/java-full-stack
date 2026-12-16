# Problem: Hash Divided String
# Approach: imple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/hash-divided-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3271_HashDividedString:
    def stringHash(self, s: str, k: int) -> str:
        a = ord("a")
        n = len(s)//k
        ans = ""
        for i in range(n):
            sub = s[i*k:(i+1)*k]
            val = 0
            for c in sub:
                val += ord(c) - a
            ans += chr(a+ val%26)
        return ans
