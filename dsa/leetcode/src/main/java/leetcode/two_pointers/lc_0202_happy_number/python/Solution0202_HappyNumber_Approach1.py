# Problem: Happy Number
# Approach: 【Video】2 solutions - Using remainder and two pointers
# Source: https://leetcode.com/problems/happy-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0202_HappyNumber_Approach1:
    def isHappy(self, n: int) -> bool:    
        visit = set()

        def get_next_number(n):    
            output = 0

            while n:
                digit = n % 10
                output += digit ** 2
                n = n // 10

            return output

        while n not in visit:
            visit.add(n)
            n = get_next_number(n)
            if n == 1:
                return True

        return False
