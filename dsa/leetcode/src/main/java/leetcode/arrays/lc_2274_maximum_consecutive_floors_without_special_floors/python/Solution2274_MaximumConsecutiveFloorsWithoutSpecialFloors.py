# Problem: Maximum Consecutive Floors Without Special Floors
# Approach: ✨SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/maximum-consecutive-floors-without-special-floors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors:
    def maxConsecutive(self, bottom: int, top: int, special: List[int]) -> int:


        special.sort()
        lst = []

        # First segment
        if special[0] > bottom:
            lst.append(special[0] - bottom)

        # Gaps between specials
        for i in range(1, len(special)):
            if special[i] - special[i - 1] > 1:
                lst.append(special[i] - special[i - 1] - 1)

        # Last segment
        if special[-1] < top:
            lst.append(top - special[-1])

        return max(lst) if lst else 0





        # Correct approach but time limit exceeded

        # special.sort()
        # temp = set(special)

        # lst = []
        # for i in range(bottom, top+1):
        #     if i in temp:
        #         lst.append('_')
        #     else:
        #         lst.append(i)
        # lst.append('_')

        # print(lst)
        # num = 0
        # temp = 0
        # for i in lst:
        #     if i != '_':
        #         temp += 1
        #     else:
        #         num = max(num, temp)
        #         temp = 0
        # return num
