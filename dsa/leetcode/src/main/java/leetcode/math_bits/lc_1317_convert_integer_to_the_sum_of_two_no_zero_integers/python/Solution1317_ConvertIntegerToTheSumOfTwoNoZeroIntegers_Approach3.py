# Problem: Convert Integer to the Sum of Two No-Zero Integers
# Approach: Constructive Spilt||beats 100%
# Source: https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3:
    def getNoZeroIntegers(self, n: int) -> List[int]:
        a, b, tens=0, 0, 1
        while n>0:
            n, d=divmod(n, 10)
            if d==0:
                a+=5*tens
                b+=5*tens
                n-=1
            elif d==1 and n>=1:
                a+=6*tens
                b+=5*tens
                n-=1
            else:
                a+=(d-d//2)*tens
                b+=(d//2)*tens
            tens*=10

        return [a, b]
