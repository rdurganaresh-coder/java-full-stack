# Problem: Smallest Value of the Rearranged Number
# Approach: Smallest Value of the Rearranged Number
# Source: https://leetcode.com/problems/smallest-value-of-the-rearranged-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2165_SmallestValueOfTheRearrangedNumber_Approach2:
    def smallestNumber(self, num: int) -> int:
        if num==0:
            return 0
        if num<0:
            return -int("".join(sorted(str(-num),reverse=True)))
        number=sorted(str(num))
        if number[0]=='0':
            for i,d in enumerate(number):
                if d!='0':
                    number[0],number[i]=number[i],number[0]
                    break
        return int("".join(number))
