# Problem: Odd String Difference
# Approach: Simple Python Code Beats-->100%
# Source: https://leetcode.com/problems/odd-string-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2451_OddStringDifference_Approach1:
    def oddString(self, words: list[str]) -> str:
        a=[]
        for i in words:
            l=[]
            for j in range(1,len(i)):
                l.append(ord(i[j])-ord(i[j-1]))
            a.append(l)
        for j in range(len(a)):
            if a[j] not in a[:j]+a[j+1:]:
                return words[j]
