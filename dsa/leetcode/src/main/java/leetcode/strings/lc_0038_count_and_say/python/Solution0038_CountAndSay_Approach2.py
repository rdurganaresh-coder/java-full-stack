# Problem: Count and Say
# Approach: 🔥BEATS 💯%🎯 | 2 : Approach For loop & REC|✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PY | DART
# Source: https://leetcode.com/problems/count-and-say/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0038_CountAndSay_Approach2:
    def countAndSay(self, n: int) -> str:
        result = "1"
        for _ in range(n - 1):
            result = self.describe(result)
        return result

    def describe(self, s: str) -> str:
        result = []
        count = 1

        for i in range(1, len(s)):
            if s[i] == s[i - 1]:
                count += 1
            else:
                result.append(f"{count}{s[i - 1]}")
                count = 1

        result.append(f"{count}{s[-1]}")
        return "".join(result)
