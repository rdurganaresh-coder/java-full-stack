# Problem: Three Divisors
# Approach: Three Divisors | Simple Counting Approach (Python)
# Source: https://leetcode.com/problems/three-divisors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1952_ThreeDivisors_Approach1:
    def isThree(self, n: int) -> bool:
        a=2
        for i in range(2,n,1):
            if n%i==0:
                a+=1
        return a==3
