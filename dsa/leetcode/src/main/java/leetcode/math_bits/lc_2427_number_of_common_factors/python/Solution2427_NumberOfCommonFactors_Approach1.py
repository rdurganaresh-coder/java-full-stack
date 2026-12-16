# Problem: Number of Common Factors
# Approach: 2427. Number of Common Factors, Time complexity: O(sqrt(N)), Space complexity: O(1)
# Source: https://leetcode.com/problems/number-of-common-factors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math

class Solution2427_NumberOfCommonFactors_Approach1:
    def commonFactors(self, num_1, num_2) -> int:
        divisors_1 = self.get_divisors(num_1)
        divisors_2 = self.get_divisors(num_2)

        return len(divisors_1.intersection(divisors_2))

    def get_divisors(self, num):
        ret_val = set()

        n = 1
        while n <= math.sqrt(num):
            if (num % n == 0) :
                if (num / n == n) :
                    ret_val.add(n)
                else :
                    ret_val.add(n)
                    ret_val.add(num//n)
            n = n + 1 

        return ret_val
