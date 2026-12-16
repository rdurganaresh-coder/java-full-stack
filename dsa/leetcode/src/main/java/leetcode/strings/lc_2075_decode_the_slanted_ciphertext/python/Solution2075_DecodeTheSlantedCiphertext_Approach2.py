# Problem: Decode the Slanted Ciphertext
# Approach: 🔥 AOT Beats 100% | SEE IT IN ACTION 🔥
# Source: https://leetcode.com/problems/decode-the-slanted-ciphertext/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2075_DecodeTheSlantedCiphertext_Approach2:
    def decodeCiphertext(self, s: str, rows: int) -> str:
        if not s:
            return s

        cols = math.ceil(len(s) / rows)
        res = []

        for start in range(cols):
            r, c = 0, start
            while r < rows and c < cols:
                res.append(s[r * cols + c])
                r += 1
                c += 1

        return ''.join(res).rstrip()
