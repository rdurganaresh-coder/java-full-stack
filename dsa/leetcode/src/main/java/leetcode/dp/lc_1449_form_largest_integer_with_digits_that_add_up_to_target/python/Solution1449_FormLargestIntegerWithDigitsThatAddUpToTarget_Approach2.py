# Problem: Form Largest Integer With Digits That Add up to Target
# Approach: Python (Simple DP)
# Source: https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2:
    def largestNumber(self, cost, target):
        import sys 

        sys.set_int_max_str_digits(10000)

        @lru_cache(None)
        def function(target):
            if target == 0:
                return 0

            max_val = float("-inf")

            for i in range(9):
                if target-cost[i] >= 0:
                    max_val = max(max_val,i+1+function(target-cost[i])*10)

            return max_val 

        val = function(target)

        if val == float("-inf"):
            return "0"

        return str(val)
