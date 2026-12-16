# Problem: Smallest Value of the Rearranged Number
# Approach: Beats 100% 🔥|| Sort Digits || Python Solution
# Source: https://leetcode.com/problems/smallest-value-of-the-rearranged-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2165_SmallestValueOfTheRearrangedNumber_Approach1:
    def smallestNumber(self, num: int) -> int:
        if num == 0:
            return 0
        elif num < 0:
            num = -num
            num = sorted(str(num), reverse = True)
            num = int(''.join(num))
            return -num
        else:
            num = str(num)
            count = num.count('0')
            num = sorted(num)
            num = num[count:count+1] + ['0']*count + num[count+1:]
            num = int(''.join(num))
            return num
