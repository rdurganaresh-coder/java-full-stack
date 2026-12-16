# Problem: Score of a String
# Approach: ✅Detailed Explanation💯Beginner Friendly🔥Simple and Easy🔥Strings🔥
# Source: https://leetcode.com/problems/score-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3110_ScoreOfAString_Approach2:
    def scoreOfString(self, s: str) -> int:
        res = 0
        for i in range(len(s) - 1):
            res += abs(ord(s[i]) - ord(s[i+1]))
        return res
