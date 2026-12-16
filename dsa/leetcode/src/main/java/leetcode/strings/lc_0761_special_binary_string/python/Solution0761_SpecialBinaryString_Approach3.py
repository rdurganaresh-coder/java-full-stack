# Problem: Special Binary String
# Approach: [Beats 100%🔥] | Hard -> Easy Explanation🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/special-binary-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0761_SpecialBinaryString_Approach3:
    def makeLargestSpecial(self, s: str) -> str:
        count = i = 0
        res = []
        for j, char in enumerate(s):
            count += 1 if char == '1' else -1
            if count == 0:
                res.append("1" + self.makeLargestSpecial(s[i + 1:j]) + "0")
                i = j + 1

        res.sort(reverse=True)
        return "".join(res)
