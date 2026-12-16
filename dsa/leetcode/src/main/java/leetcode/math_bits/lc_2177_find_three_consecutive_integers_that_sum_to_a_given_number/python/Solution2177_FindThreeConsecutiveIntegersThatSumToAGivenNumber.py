# Problem: Find Three Consecutive Integers That Sum to a Given Number
# Approach: optimal approach
# Source: https://leetcode.com/problems/find-three-consecutive-integers-that-sum-to-a-given-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber:
    def sumOfThree(self, num: int) -> List[int]:
        s = []
        if (num-3)%3==0: #to find the first number
            x=(num-3)//3 # here x and x+1 and x+2 are the required numbers so mathimatically x(x+1)(x+2)=nums by changings we can write x=(nums-3)//3
            s.append(x)
            s.append(x+1)
            s.append(x+2)
        return s
