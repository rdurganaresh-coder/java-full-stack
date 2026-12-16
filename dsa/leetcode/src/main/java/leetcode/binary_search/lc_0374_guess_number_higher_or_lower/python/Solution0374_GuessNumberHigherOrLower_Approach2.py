# Problem: Guess Number Higher or Lower
# Approach: Python 3   ||   7 lines,  binary search, w/ explanation and example   ||   T/S: 99%  / 99%
# Source: https://leetcode.com/problems/guess-number-higher-or-lower/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0374_GuessNumberHigherOrLower_Approach2:
    def guessNumber(self, n: int) -> int:

        l, r= 1, n                          #     Ex: n = 20  pick = 8
                                            #
        while r >= l:                       #       l     r     m   guess(m)  
                                            #      –––   –––   –––    ––––
            m = (l + r)//2                  #       1     20    10     -1
            query =  guess(m)		        #       1     10     5     -1
                                            #       6     10     8      0
            if query ==  1: l = m+1         #                    |       
            elif query == -1: r = m         #                  answer

            else: return m
