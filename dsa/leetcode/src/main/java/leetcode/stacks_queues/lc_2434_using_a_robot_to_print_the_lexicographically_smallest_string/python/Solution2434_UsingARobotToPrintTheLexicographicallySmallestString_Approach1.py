# Problem: Using a Robot to Print the Lexicographically Smallest String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1:
    def robotWithString(self, s: str) -> str:
        cnt = Counter(s)
        stack = []
        res = []
        minCharacter = "a"
        for c in s:
            stack.append(c)
            cnt[c] -= 1
            while minCharacter != "z" and cnt[minCharacter] == 0:
                minCharacter = chr(ord(minCharacter) + 1)
            while stack and stack[-1] <= minCharacter:
                res.append(stack.pop())
        return "".join(res)
