# Problem: Evaluate the Bracket Pairs of a String
# Approach: God is Great 475
# Source: https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1807_EvaluateTheBracketPairsOfAString_Approach3:
    def evaluate(self, s: str, knowledge: list[list[str]]) -> str:
        mp = {k: v for k, v in knowledge}
        ans = []
        i = 0
        while i < len(s):
            if s[i] == '(':
                i += 1
                key = []
                while s[i] != ')':
                    key.append(s[i])
                    i += 1
                i += 1
                ans.append(mp.get("".join(key), "?"))
            else:
                ans.append(s[i])
                i += 1
        return "".join(ans)
