# Problem: Three Divisors
# Approach: Easy Simple SOlution Iterate from 1 to n//2 
# Source: https://leetcode.com/problems/three-divisors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1952_ThreeDivisors_Approach2:
    def isThree(self, n: int) -> bool:
        count=1
        x=n//2+1
        for i in range(1,x):
            if n%i==0:
                count+=1

        if count==3:
            return True
        else:
            return False
