# Problem: Backspace String Compare
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/backspace-string-compare/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0844_BackspaceStringCompare_Approach1(object):
    def backspaceCompare(self, S, T):
        def build(S):
            ans = []
            for c in S:
                if c != '#':
                    ans.append(c)
                elif ans:
                    ans.pop()
            return "".join(ans)
        return build(S) == build(T)
