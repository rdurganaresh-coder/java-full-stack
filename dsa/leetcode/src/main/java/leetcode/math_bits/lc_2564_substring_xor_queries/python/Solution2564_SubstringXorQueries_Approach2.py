# Problem: Substring XOR Queries
# Approach: 🔥 Bitwise Brilliance: XOR + Substrings = Magic! 🧠⚡
# Source: https://leetcode.com/problems/substring-xor-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2564_SubstringXorQueries_Approach2:
    def substringXorQueries(self, s: str, queries: List[List[int]]) -> List[List[int]]:
        hmap = {}
        n = len(s)

        for l in range(n):
            if s[l] == '0':
                if 0 not in hmap:
                    hmap[0] = [l, l]
                continue

            num = 0
            for r in range(l, min(n, l + 30)):
                num = (num << 1) | int(s[r])
                if num not in hmap:
                    hmap[num] = [l, r]

        res = []
        for a, b in queries:
            target = a ^ b
            res.append(hmap.get(target, [-1, -1]))
        return res
