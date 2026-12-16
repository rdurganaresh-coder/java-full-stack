# Problem: Minimum Moves to Convert String
# Approach: Simple Python Code 
# Source: https://leetcode.com/problems/minimum-moves-to-convert-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2027_MinimumMovesToConvertString_Approach2:
    def minimumMoves(self, s: str) -> int:
        c=0
        i=0
        while i<len(s):
            if s[i]=="X":
                v=s[i:i+3]
                if "X" in v:
                    c+=1
                i+=3
            else:
                i+=1
        return c
