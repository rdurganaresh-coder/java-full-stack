# Problem: Beautiful Arrangement II
# Approach: Fastest and simplest algorithm
# Source: https://leetcode.com/problems/beautiful-arrangement-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0667_BeautifulArrangementIi_Approach3:
    def constructArray(self, n: int, k: int) -> List[int]:
        res = []
        left, right = 1, n

        # 1,2,3... 
        for i in range(n-k):
            res.append(left)
            left += 1

        # maximum element at (n-k)th index
        res.append(right)
        right -= 1

        # for index b/w [n-k+1,n) -> alternate b/w min and max
        add_left = True
        for i in range(n-k+1, n):
            if add_left:
                res.append(left)
                left += 1
            else:
                res.append(right)
                right -= 1

            add_left = not add_left

        return res
