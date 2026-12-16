# Problem: Decode String
# Approach: Recursive Decode DFS | Complete Guide | Multiple Languages | Beat 100% ✔️
# Source: https://leetcode.com/problems/decode-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0394_DecodeString_Approach1:
    def decodeString(self, s: str) -> str:
        self.i = 0
        return self.decode(s)
    def decode(self, s: str) -> str:
        res, num = "", 0
        while self.i < len(s):
            c = s[self.i]
            if c.isdigit():
                num = num * 10 + int(c)
                self.i += 1
            elif c == '[':
                self.i += 1
                inner = self.decode(s)
                res += inner * num
                num = 0
            elif c == ']':
                self.i += 1
                return res
            else:
                res += c
                self.i += 1
        return res
