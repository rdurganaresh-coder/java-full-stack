# Problem: Number of Beautiful Pairs
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/number-of-beautiful-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import gcd

class Solution2748_NumberOfBeautifulPairs_Approach1:
    def countBeautifulPairs(self, nums: list[int]) -> int:
        n = len(nums)
        firstDig = [int(str(x)[0]) for x in nums]
        lastDig = [x % 10 for x in nums]
        cnt = 0
        for i in range(n):
            for j in range(i+1, n):
                if gcd(firstDig[i], lastDig[j]) == 1:
                    cnt += 1
        return cnt
