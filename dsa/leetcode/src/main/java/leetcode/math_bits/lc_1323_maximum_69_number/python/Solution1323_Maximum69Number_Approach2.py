# Problem: Maximum 69 Number
# Approach: Single loop no string||C++ Py3 beats 100%
# Source: https://leetcode.com/problems/maximum-69-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1323_Maximum69Number_Approach2:
    def maximum69Number (self, num: int) -> int:
        three10=(0, 3, 30, 300, 3000)# tuple is faster than list
        a, n, d=-1, num, 0
        while n>0:
            n, r=divmod(n, 10)
            if r==6: 
                a=d
            d+=1
        return num+three10[a+1]
