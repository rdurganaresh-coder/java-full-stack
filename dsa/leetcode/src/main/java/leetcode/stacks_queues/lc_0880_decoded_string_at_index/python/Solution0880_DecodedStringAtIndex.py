# Problem: Decoded String at Index
# Approach: Python 3   ||   11 lines, w/ example   ||   T/S: 96%/99%
# Source: https://leetcode.com/problems/decoded-string-at-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0880_DecodedStringAtIndex:
    def decodeAtIndex(self, s: str, k: int) -> str:

        while k:
            Len = 0                                     #  Ex: s = "leet2code3"    k = 16
                                                        #           0123456789
            for i,ch in enumerate(s):
                prev = Len                              #    i    ch   Len     k
                                                        #   –––   –––  –––    ––– 
                if ch.isalpha():                        #    0     l     1     16
                    Len+= 1                             #    1     e     2
                                                        #    2     e     3
                    if Len == k: return ch              #    3     t     4
                                                        #    4     6    24
                else:                                   #  Because Len >= k, k = 1+(16-1)%4
                    Len*= int(ch)                       # 
                                                        #    0     l     0      4  
                    if Len >= k:                        #    1     e     2
                        k = 1 + (k-1)% prev             #    2     3     3
                                                        #    3     t     4
                                                        #   Because Len == k, answer is t
