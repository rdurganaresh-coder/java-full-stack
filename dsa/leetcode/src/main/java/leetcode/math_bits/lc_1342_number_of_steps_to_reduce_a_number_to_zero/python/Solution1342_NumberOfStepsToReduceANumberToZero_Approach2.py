# Problem: Number of Steps to Reduce a Number to Zero
# Approach: Simple & Clean | Beats 100% | Straingtforward | Easy Explanation | Super Efficient
# Source: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1342_NumberOfStepsToReduceANumberToZero_Approach2(object):
    def numberOfSteps(self, num):
        count  = 0
        while num > 0:
            if num % 2 == 0:
                num //= 2
                count += 1
            else:
                num -= 1
                count += 1
        return count
