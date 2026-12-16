# Problem: Magical String
# Approach: Clean & Easy-to-Understand Python3 Solution | Beats 98.11%
# Source: https://leetcode.com/problems/magical-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0481_MagicalString:
    def magicalString(self, n: int) -> int:
        s=[1,2,2]
        i=2
        c=1
        while len(s)<=n:
            q=s[i]
            if q==1:
                s.append(c)
                i+=1
            else:
                s.append(c)
                s.append(c)
                i+=1
            c=2 if c==1 else 1
        ss=s[:n]
        return ss.count(1)
